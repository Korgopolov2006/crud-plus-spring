package com.mpt.journal.service;

import com.mpt.journal.entity.GroupEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface GroupService {
    // Основные CRUD операции
    Page<GroupEntity> findAllGroups(Pageable pageable);
    Page<GroupEntity> findAllActiveGroups(Pageable pageable);
    GroupEntity findGroupById(Long id);
    GroupEntity addGroup(GroupEntity group);
    GroupEntity updateGroup(GroupEntity group);
    
    // Удаление
    void deleteGroup(Long id);
    void softDeleteGroup(Long id);
    void softDeleteGroups(List<Long> ids);
    void hardDeleteGroups(List<Long> ids);
    
    // Поиск
    Page<GroupEntity> searchGroups(String searchTerm, Pageable pageable);
}
