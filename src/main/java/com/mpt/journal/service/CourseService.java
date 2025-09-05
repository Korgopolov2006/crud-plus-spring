package com.mpt.journal.service;

import com.mpt.journal.entity.CourseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {
    // Основные CRUD операции
    Page<CourseEntity> findAllCourses(Pageable pageable);
    Page<CourseEntity> findAllActiveCourses(Pageable pageable);
    CourseEntity findCourseById(Long id);
    CourseEntity addCourse(CourseEntity course);
    CourseEntity updateCourse(CourseEntity course);
    
    // Удаление
    void deleteCourse(Long id);
    void softDeleteCourse(Long id);
    void softDeleteCourses(List<Long> ids);
    void hardDeleteCourses(List<Long> ids);
    
    // Поиск
    Page<CourseEntity> searchCourses(String searchTerm, Pageable pageable);
    Page<CourseEntity> findByInstructor(String instructor, Pageable pageable);
}
