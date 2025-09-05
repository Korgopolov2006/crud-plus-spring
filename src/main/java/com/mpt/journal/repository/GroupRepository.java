package com.mpt.journal.repository;

import com.mpt.journal.entity.GroupEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<GroupEntity, Long> {
    
    // Поиск по названию группы
    @Query("SELECT g FROM GroupEntity g WHERE g.deleted = false AND " +
           "LOWER(g.groupName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<GroupEntity> findByGroupNameContaining(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    // Получение всех активных групп
    Page<GroupEntity> findByDeletedFalse(Pageable pageable);
    
    // Множественное логическое удаление
    @Query("UPDATE GroupEntity g SET g.deleted = true WHERE g.id IN :ids")
    void softDeleteByIds(@Param("ids") List<Long> ids);
    
    // Множественное физическое удаление
    void deleteByIdIn(List<Long> ids);
}
