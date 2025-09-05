package com.mpt.journal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Entity
@Table(name = "courses")
public class CourseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название курса не может быть пустым")
    @Size(min = 2, max = 100, message = "Название курса должно содержать от 2 до 100 символов")
    @Column(name = "course_name", nullable = false)
    private String courseName;
    
    @NotBlank(message = "Имя преподавателя не может быть пустым")
    @Size(min = 2, max = 100, message = "Имя преподавателя должно содержать от 2 до 100 символов")
    @Column(name = "instructor", nullable = false)
    private String instructor;
    
    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;
    
    @ManyToMany(mappedBy = "courses", fetch = FetchType.LAZY)
    private List<StudentEntity> students;
    
    public CourseEntity() {}
    
    public CourseEntity(String courseName, String instructor) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.deleted = false;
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
    
    public Boolean getDeleted() {
        return deleted;
    }
    
    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }
    
    public List<StudentEntity> getStudents() {
        return students;
    }
    
    public void setStudents(List<StudentEntity> students) {
        this.students = students;
    }
}
