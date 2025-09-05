package com.mpt.journal.service;

import com.mpt.journal.entity.CourseEntity;
import com.mpt.journal.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public Page<CourseEntity> findAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    @Override
    public Page<CourseEntity> findAllActiveCourses(Pageable pageable) {
        return courseRepository.findByDeletedFalse(pageable);
    }

    @Override
    public CourseEntity findCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Override
    public CourseEntity addCourse(CourseEntity course) {
        course.setDeleted(false);
        return courseRepository.save(course);
    }

    @Override
    public CourseEntity updateCourse(CourseEntity course) {
        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    @Override
    public void softDeleteCourse(Long id) {
        CourseEntity course = courseRepository.findById(id).orElse(null);
        if (course != null) {
            course.setDeleted(true);
            courseRepository.save(course);
        }
    }

    @Override
    public void softDeleteCourses(List<Long> ids) {
        courseRepository.softDeleteByIds(ids);
    }

    @Override
    public void hardDeleteCourses(List<Long> ids) {
        courseRepository.deleteByIdIn(ids);
    }

    @Override
    public Page<CourseEntity> searchCourses(String searchTerm, Pageable pageable) {
        return courseRepository.findByCourseNameContaining(searchTerm, pageable);
    }

    @Override
    public Page<CourseEntity> findByInstructor(String instructor, Pageable pageable) {
        return courseRepository.findByInstructorContaining(instructor, pageable);
    }
}
