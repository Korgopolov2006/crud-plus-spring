package com.mpt.journal.service;

import com.mpt.journal.entity.StudentEntity;
import com.mpt.journal.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Page<StudentEntity> findAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    @Override
    public Page<StudentEntity> findAllActiveStudents(Pageable pageable) {
        return studentRepository.findByDeletedFalse(pageable);
    }

    @Override
    public StudentEntity findStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public StudentEntity addStudent(StudentEntity student) {
        student.setDeleted(false);
        return studentRepository.save(student);
    }

    @Override
    public StudentEntity updateStudent(StudentEntity student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public void softDeleteStudent(Long id) {
        StudentEntity student = studentRepository.findById(id).orElse(null);
        if (student != null) {
            student.setDeleted(true);
            studentRepository.save(student);
        }
    }

    @Override
    public void softDeleteStudents(List<Long> ids) {
        studentRepository.softDeleteByIds(ids);
    }

    @Override
    public void hardDeleteStudents(List<Long> ids) {
        studentRepository.deleteByIdIn(ids);
    }

    @Override
    public Page<StudentEntity> searchStudents(String searchTerm, Pageable pageable) {
        return studentRepository.findBySearchTerm(searchTerm, pageable);
    }

    @Override
    public Page<StudentEntity> filterStudents(Long groupId, Long courseId, String searchTerm, Pageable pageable) {
        return studentRepository.findByFilters(groupId, courseId, searchTerm, pageable);
    }

    @Override
    public Page<StudentEntity> findByGroup(Long groupId, Pageable pageable) {
        return studentRepository.findByGroupId(groupId, pageable);
    }

    @Override
    public Page<StudentEntity> findByCourse(Long courseId, Pageable pageable) {
        return studentRepository.findByCourseId(courseId, pageable);
    }

    @Override
    public Page<StudentEntity> findByDeletedStatus(Boolean deleted, Pageable pageable) {
        return studentRepository.findByDeletedStatus(deleted, pageable);
    }
}
