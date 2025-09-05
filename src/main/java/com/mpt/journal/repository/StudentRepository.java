package com.mpt.journal.repository;

import com.mpt.journal.entity.StudentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    
    // Поиск по различным параметрам (кроме id)
    @Query("SELECT s FROM StudentEntity s WHERE s.deleted = false AND " +
           "(LOWER(s.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.middleName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.phone) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<StudentEntity> findBySearchTerm(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    // Фильтрация по группе
    @Query("SELECT s FROM StudentEntity s WHERE s.deleted = false AND s.group.id = :groupId")
    Page<StudentEntity> findByGroupId(@Param("groupId") Long groupId, Pageable pageable);
    
    // Фильтрация по курсу
    @Query("SELECT DISTINCT s FROM StudentEntity s JOIN s.courses c WHERE s.deleted = false AND c.id = :courseId")
    Page<StudentEntity> findByCourseId(@Param("courseId") Long courseId, Pageable pageable);
    
    // Фильтрация по статусу (активные/удаленные)
    @Query("SELECT s FROM StudentEntity s WHERE s.deleted = :deleted")
    Page<StudentEntity> findByDeletedStatus(@Param("deleted") Boolean deleted, Pageable pageable);
    
    // Комбинированная фильтрация
    @Query("SELECT s FROM StudentEntity s WHERE s.deleted = false AND " +
           "(:groupId IS NULL OR s.group.id = :groupId) AND " +
           "(:courseId IS NULL OR EXISTS (SELECT 1 FROM s.courses c WHERE c.id = :courseId)) AND " +
           "(:searchTerm IS NULL OR " +
           "LOWER(s.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.middleName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.phone) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<StudentEntity> findByFilters(@Param("groupId") Long groupId, 
                                     @Param("courseId") Long courseId, 
                                     @Param("searchTerm") String searchTerm, 
                                     Pageable pageable);
    
    // Получение всех активных студентов с пагинацией
    Page<StudentEntity> findByDeletedFalse(Pageable pageable);
    
    // Получение всех студентов (включая удаленные) с пагинацией
    Page<StudentEntity> findAll(Pageable pageable);
    
    // Множественное логическое удаление
    @Query("UPDATE StudentEntity s SET s.deleted = true WHERE s.id IN :ids")
    void softDeleteByIds(@Param("ids") List<Long> ids);
    
    // Множественное физическое удаление
    void deleteByIdIn(List<Long> ids);
}
