package com.mpt.journal.controller;

import com.mpt.journal.entity.CourseEntity;
import com.mpt.journal.dto.CourseFormDto;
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
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/courses")
    public String getAllCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String instructor,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            Model model) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<CourseEntity> courses;
        
        if (search != null && !search.trim().isEmpty()) {
            courses = courseService.searchCourses(search.trim(), pageable);
        } else if (instructor != null && !instructor.trim().isEmpty()) {
            courses = courseService.findByInstructor(instructor.trim(), pageable);
        } else if (showDeleted) {
            courses = courseService.findAllCourses(pageable);
        } else {
            courses = courseService.findAllActiveCourses(pageable);
        }
        
        model.addAttribute("courses", courses);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", courses.getTotalPages());
        model.addAttribute("totalElements", courses.getTotalElements());
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("search", search);
        model.addAttribute("instructor", instructor);
        model.addAttribute("showDeleted", showDeleted);
        
        // Добавляем DTO для формы (если есть ошибки валидации)
        if (!model.containsAttribute("courseDto")) {
            model.addAttribute("courseDto", new CourseFormDto());
        }
        
        return "courseList";
    }

    @PostMapping("/courses/add")
    public String addCourse(@Valid CourseFormDto courseDto, 
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.courseDto", bindingResult);
            redirectAttributes.addFlashAttribute("courseDto", courseDto);
            return "redirect:/courses";
        }
        
        CourseEntity newCourse = new CourseEntity(courseDto.getCourseName(), courseDto.getInstructor());
        courseService.addCourse(newCourse);
        redirectAttributes.addFlashAttribute("success", "Курс успешно добавлен!");
        return "redirect:/courses";
    }

    @PostMapping("/courses/update")
    public String updateCourse(@Valid CourseFormDto courseDto,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.courseDto", bindingResult);
            redirectAttributes.addFlashAttribute("courseDto", courseDto);
            return "redirect:/courses";
        }
        
        CourseEntity course = courseService.findCourseById(courseDto.getId());
        if (course != null) {
            course.setCourseName(courseDto.getCourseName());
            course.setInstructor(courseDto.getInstructor());
            courseService.updateCourse(course);
            redirectAttributes.addFlashAttribute("success", "Курс успешно обновлен!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Курс не найден!");
        }
        return "redirect:/courses";
    }

    @PostMapping("/courses/delete")
    public String deleteCourse(@RequestParam Long id, 
                              @RequestParam(defaultValue = "soft") String deleteType) {
        if ("hard".equals(deleteType)) {
            courseService.deleteCourse(id);
        } else {
            courseService.softDeleteCourse(id);
        }
        return "redirect:/courses";
    }
    
    @PostMapping("/courses/bulk-delete")
    public String bulkDeleteCourses(@RequestParam String courseIds,
                                   @RequestParam(defaultValue = "soft") String deleteType) {
        List<Long> ids = Arrays.stream(courseIds.split(","))
                .map(String::trim)
                .map(Long::parseLong)
                .collect(Collectors.toList());
        
        if ("hard".equals(deleteType)) {
            courseService.hardDeleteCourses(ids);
        } else {
            courseService.softDeleteCourses(ids);
        }
        return "redirect:/courses";
    }
    
    @PostMapping("/courses/restore")
    public String restoreCourse(@RequestParam Long id) {
        CourseEntity course = courseService.findCourseById(id);
        if (course != null) {
            course.setDeleted(false);
            courseService.updateCourse(course);
        }
        return "redirect:/courses?showDeleted=true";
    }
}
