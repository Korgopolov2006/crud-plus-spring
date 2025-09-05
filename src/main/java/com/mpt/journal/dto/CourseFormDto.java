package com.mpt.journal.dto;

import jakarta.validation.constraints.*;

public class CourseFormDto {
    private Long id;
    
    @NotBlank(message = "Название курса не может быть пустым")
    @Size(min = 2, max = 100, message = "Название курса должно содержать от 2 до 100 символов")
    private String courseName;
    
    @NotBlank(message = "Имя преподавателя не может быть пустым")
    @Size(min = 2, max = 100, message = "Имя преподавателя должно содержать от 2 до 100 символов")
    private String instructor;
    
    // Конструкторы
    public CourseFormDto() {}
    
    public CourseFormDto(String courseName, String instructor) {
        this.courseName = courseName;
        this.instructor = instructor;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public String getInstructor() {
        return instructor;
    }
    
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
}
