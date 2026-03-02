package com.codecrafthub.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
public class Course {
    private int id;
    @NotBlank private String name;
    @NotBlank private String description;
    @NotNull @JsonFormat(pattern = "yyyy-MM-dd") private LocalDate targetDate;
    @NotBlank @Pattern(regexp = "Not Started|In Progress|Completed") private String status;
    private LocalDateTime createdAt;
    public Course() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
