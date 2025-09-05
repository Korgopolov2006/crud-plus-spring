package com.mpt.journal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Entity
@Table(name = "groups")
public class GroupEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название группы не может быть пустым")
    @Size(min = 2, max = 100, message = "Название группы должно содержать от 2 до 100 символов")
    @Column(name = "group_name", nullable = false)
    private String groupName;
    
    @Size(max = 500, message = "Описание не должно превышать 500 символов")
    @Column(name = "description")
    private String description;
    
    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;
    
    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<StudentEntity> students;
    
    public GroupEntity() {}
    
    public GroupEntity(String groupName, String description) {
        this.groupName = groupName;
        this.description = description;
        this.deleted = false;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getGroupName() {
        return groupName;
    }
    
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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
