package com.mpt.journal.service;

import com.mpt.journal.entity.StudentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
    // Основные CRUD операции
    Page<StudentEntity> findAllStudents(Pageable pageable);
    Page<StudentEntity> findAllActiveStudents(Pageable pageable);
    StudentEntity findStudentById(Long id);
    StudentEntity addStudent(StudentEntity student);
    StudentEntity updateStudent(StudentEntity student);
    
    // Удаление
    void deleteStudent(Long id);
    void softDeleteStudent(Long id);
    void softDeleteStudents(List<Long> ids);
    void hardDeleteStudents(List<Long> ids);
    
    // Поиск и фильтрация
    Page<StudentEntity> searchStudents(String searchTerm, Pageable pageable);
    Page<StudentEntity> filterStudents(Long groupId, Long courseId, String searchTerm, Pageable pageable);
    Page<StudentEntity> findByGroup(Long groupId, Pageable pageable);
    Page<StudentEntity> findByCourse(Long courseId, Pageable pageable);
    Page<StudentEntity> findByDeletedStatus(Boolean deleted, Pageable pageable);
}
