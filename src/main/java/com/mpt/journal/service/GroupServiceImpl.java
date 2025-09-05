package com.mpt.journal.service;

import com.mpt.journal.entity.GroupEntity;
import com.mpt.journal.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GroupServiceImpl implements GroupService {

    @Autowired
    private GroupRepository groupRepository;

    @Override
    public Page<GroupEntity> findAllGroups(Pageable pageable) {
        return groupRepository.findAll(pageable);
    }

    @Override
    public Page<GroupEntity> findAllActiveGroups(Pageable pageable) {
        return groupRepository.findByDeletedFalse(pageable);
    }

    @Override
    public GroupEntity findGroupById(Long id) {
        return groupRepository.findById(id).orElse(null);
    }

    @Override
    public GroupEntity addGroup(GroupEntity group) {
        group.setDeleted(false);
        return groupRepository.save(group);
    }

    @Override
    public GroupEntity updateGroup(GroupEntity group) {
        return groupRepository.save(group);
    }

    @Override
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }

    @Override
    public void softDeleteGroup(Long id) {
        GroupEntity group = groupRepository.findById(id).orElse(null);
        if (group != null) {
            group.setDeleted(true);
            groupRepository.save(group);
        }
    }

    @Override
    public void softDeleteGroups(List<Long> ids) {
        groupRepository.softDeleteByIds(ids);
    }

    @Override
    public void hardDeleteGroups(List<Long> ids) {
        groupRepository.deleteByIdIn(ids);
    }

    @Override
    public Page<GroupEntity> searchGroups(String searchTerm, Pageable pageable) {
        return groupRepository.findByGroupNameContaining(searchTerm, pageable);
    }
}
