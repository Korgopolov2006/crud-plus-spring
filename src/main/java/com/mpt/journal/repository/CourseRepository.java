package com.mpt.journal.repository;

import com.mpt.journal.entity.CourseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity, Long> {
    
    // Поиск по названию курса
    @Query("SELECT c FROM CourseEntity c WHERE c.deleted = false AND " +
           "LOWER(c.courseName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<CourseEntity> findByCourseNameContaining(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    // Поиск по преподавателю
    @Query("SELECT c FROM CourseEntity c WHERE c.deleted = false AND " +
           "LOWER(c.instructor) LIKE LOWER(CONCAT('%', :instructor, '%'))")
    Page<CourseEntity> findByInstructorContaining(@Param("instructor") String instructor, Pageable pageable);
    
    // Получение всех активных курсов
    Page<CourseEntity> findByDeletedFalse(Pageable pageable);
    
    // Множественное логическое удаление
    @Query("UPDATE CourseEntity c SET c.deleted = true WHERE c.id IN :ids")
    void softDeleteByIds(@Param("ids") List<Long> ids);
    
    // Множественное физическое удаление
    void deleteByIdIn(List<Long> ids);
}
