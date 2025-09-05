package com.mpt.journal.controller;

import com.mpt.journal.entity.StudentEntity;
import com.mpt.journal.entity.GroupEntity;
import com.mpt.journal.dto.StudentFormDto;
import com.mpt.journal.service.StudentService;
import com.mpt.journal.service.GroupService;
import com.mpt.journal.service.CourseService;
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
public class StudentController {

    @Autowired
    private StudentService studentService;
    
    @Autowired
    private GroupService groupService;
    
    @Autowired
    private CourseService courseService;

    @GetMapping("/students")
    public String getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long groupId,
            @RequestParam(required = false) Long courseId,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            Model model) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<StudentEntity> students;
        
        if (search != null && !search.trim().isEmpty()) {
            students = studentService.searchStudents(search.trim(), pageable);
        } else if (groupId != null || courseId != null || (search != null && !search.trim().isEmpty())) {
            students = studentService.filterStudents(groupId, courseId, search, pageable);
        } else if (showDeleted) {
            students = studentService.findByDeletedStatus(true, pageable);
        } else {
            students = studentService.findAllActiveStudents(pageable);
        }
        
        model.addAttribute("students", students);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", students.getTotalPages());
        model.addAttribute("totalElements", students.getTotalElements());
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("search", search);
        model.addAttribute("groupId", groupId);
        model.addAttribute("courseId", courseId);
        model.addAttribute("showDeleted", showDeleted);
        
        // Добавляем списки для фильтров
        model.addAttribute("groups", groupService.findAllActiveGroups(PageRequest.of(0, 100)).getContent());
        model.addAttribute("courses", courseService.findAllActiveCourses(PageRequest.of(0, 100)).getContent());
        
        // Добавляем DTO для формы (если есть ошибки валидации)
        if (!model.containsAttribute("studentDto")) {
            model.addAttribute("studentDto", new StudentFormDto());
        }
        
        return "studentList";
    }

    @PostMapping("/students/add")
    public String addStudent(@Valid StudentFormDto studentDto, 
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.studentDto", bindingResult);
            redirectAttributes.addFlashAttribute("studentDto", studentDto);
            return "redirect:/students";
        }
        
        StudentEntity newStudent = new StudentEntity(
            studentDto.getName(), 
            studentDto.getLastName(), 
            studentDto.getFirstName(), 
            studentDto.getMiddleName()
        );
        newStudent.setEmail(studentDto.getEmail());
        newStudent.setPhone(studentDto.getPhone());
        
        if (studentDto.getGroupId() != null) {
            GroupEntity group = groupService.findGroupById(studentDto.getGroupId());
            newStudent.setGroup(group);
        }
        
        studentService.addStudent(newStudent);
        redirectAttributes.addFlashAttribute("success", "Студент успешно добавлен!");
        return "redirect:/students";
    }

    @PostMapping("/students/update")
    public String updateStudent(@Valid StudentFormDto studentDto,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.studentDto", bindingResult);
            redirectAttributes.addFlashAttribute("studentDto", studentDto);
            return "redirect:/students";
        }
        
        StudentEntity student = studentService.findStudentById(studentDto.getId());
        if (student != null) {
            student.setName(studentDto.getName());
            student.setLastName(studentDto.getLastName());
            student.setFirstName(studentDto.getFirstName());
            student.setMiddleName(studentDto.getMiddleName());
            student.setEmail(studentDto.getEmail());
            student.setPhone(studentDto.getPhone());
            
            if (studentDto.getGroupId() != null) {
                GroupEntity group = groupService.findGroupById(studentDto.getGroupId());
                student.setGroup(group);
            } else {
                student.setGroup(null);
            }
            
            studentService.updateStudent(student);
            redirectAttributes.addFlashAttribute("success", "Студент успешно обновлен!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Студент не найден!");
        }
        return "redirect:/students";
    }

    @PostMapping("/students/delete")
    public String deleteStudent(@RequestParam Long id, 
                               @RequestParam(defaultValue = "soft") String deleteType) {
        if ("hard".equals(deleteType)) {
            studentService.deleteStudent(id);
        } else {
            studentService.softDeleteStudent(id);
        }
        return "redirect:/students";
    }
    
    @PostMapping("/students/bulk-delete")
    public String bulkDeleteStudents(@RequestParam String studentIds,
                                   @RequestParam(defaultValue = "soft") String deleteType) {
        List<Long> ids = Arrays.stream(studentIds.split(","))
                .map(String::trim)
                .map(Long::parseLong)
                .collect(Collectors.toList());
        
        if ("hard".equals(deleteType)) {
            studentService.hardDeleteStudents(ids);
        } else {
            studentService.softDeleteStudents(ids);
        }
        return "redirect:/students";
    }
    
    @PostMapping("/students/restore")
    public String restoreStudent(@RequestParam Long id) {
        StudentEntity student = studentService.findStudentById(id);
        if (student != null) {
            student.setDeleted(false);
            studentService.updateStudent(student);
        }
        return "redirect:/students?showDeleted=true";
    }
}
