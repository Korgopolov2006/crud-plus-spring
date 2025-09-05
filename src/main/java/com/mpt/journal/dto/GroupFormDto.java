package com.mpt.journal.dto;

import jakarta.validation.constraints.*;

public class GroupFormDto {
    private Long id;
    
    @NotBlank(message = "Название группы не может быть пустым")
    @Size(min = 2, max = 100, message = "Название группы должно содержать от 2 до 100 символов")
    private String groupName;
    
    @Size(max = 500, message = "Описание не должно превышать 500 символов")
    private String description;
    
    // Конструкторы
    public GroupFormDto() {}
    
    public GroupFormDto(String groupName, String description) {
        this.groupName = groupName;
        this.description = description;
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
}
