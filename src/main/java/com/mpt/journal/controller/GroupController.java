package com.mpt.journal.controller;

import com.mpt.journal.entity.GroupEntity;
import com.mpt.journal.dto.GroupFormDto;
import com.mpt.journal.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class GroupController {

    @Autowired
    private GroupService groupService;

    @GetMapping("/groups")
    public String getAllGroups(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            Model model) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<GroupEntity> groups;
        
        if (search != null && !search.trim().isEmpty()) {
            groups = groupService.searchGroups(search.trim(), pageable);
        } else if (showDeleted) {
            groups = groupService.findAllGroups(pageable);
        } else {
            groups = groupService.findAllActiveGroups(pageable);
        }
        
        model.addAttribute("groups", groups);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", groups.getTotalPages());
        model.addAttribute("totalElements", groups.getTotalElements());
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("search", search);
        model.addAttribute("showDeleted", showDeleted);
        
        // Добавляем DTO для формы (если есть ошибки валидации)
        if (!model.containsAttribute("groupDto")) {
            model.addAttribute("groupDto", new GroupFormDto());
        }
        
        return "groupList";
    }

    @PostMapping("/groups/add")
    public String addGroup(@Valid GroupFormDto groupDto, 
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.groupDto", bindingResult);
            redirectAttributes.addFlashAttribute("groupDto", groupDto);
            return "redirect:/groups";
        }
        
        GroupEntity newGroup = new GroupEntity(groupDto.getGroupName(), groupDto.getDescription());
        groupService.addGroup(newGroup);
        redirectAttributes.addFlashAttribute("success", "Группа успешно добавлена!");
        return "redirect:/groups";
    }

    @PostMapping("/groups/update")
    public String updateGroup(@Valid GroupFormDto groupDto,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.groupDto", bindingResult);
            redirectAttributes.addFlashAttribute("groupDto", groupDto);
            return "redirect:/groups";
        }
        
        GroupEntity group = groupService.findGroupById(groupDto.getId());
        if (group != null) {
            group.setGroupName(groupDto.getGroupName());
            group.setDescription(groupDto.getDescription());
            groupService.updateGroup(group);
            redirectAttributes.addFlashAttribute("success", "Группа успешно обновлена!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Группа не найдена!");
        }
        return "redirect:/groups";
    }

    @PostMapping("/groups/delete")
    public String deleteGroup(@RequestParam Long id, 
                             @RequestParam(defaultValue = "soft") String deleteType) {
        if ("hard".equals(deleteType)) {
            groupService.deleteGroup(id);
        } else {
            groupService.softDeleteGroup(id);
        }
        return "redirect:/groups";
    }
    
    @PostMapping("/groups/bulk-delete")
    public String bulkDeleteGroups(@RequestParam String groupIds,
                                  @RequestParam(defaultValue = "soft") String deleteType) {
        List<Long> ids = Arrays.stream(groupIds.split(","))
                .map(String::trim)
                .map(Long::parseLong)
                .collect(Collectors.toList());
        
        if ("hard".equals(deleteType)) {
            groupService.hardDeleteGroups(ids);
        } else {
            groupService.softDeleteGroups(ids);
        }
        return "redirect:/groups";
    }
    
    @PostMapping("/groups/restore")
    public String restoreGroup(@RequestParam Long id) {
        GroupEntity group = groupService.findGroupById(id);
        if (group != null) {
            group.setDeleted(false);
            groupService.updateGroup(group);
        }
        return "redirect:/groups?showDeleted=true";
    }
}
