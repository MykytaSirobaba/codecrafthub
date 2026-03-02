package com.codecrafthub.controller;

import com.codecrafthub.model.Course;
import com.codecrafthub.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService s;

    public CourseController(CourseService s) { this.s = s; }

    @GetMapping
    public List<Course> getAll() { return s.getAll(); }

    // НОВИЙ ЕНДПОІНТ ДЛЯ СТАТИСТИКИ (має бути вище за /{id}, щоб уникнути конфліктів)
    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        return s.getStats();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> get(@PathVariable int id) {
        return s.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Course create(@Valid @RequestBody Course c) { return s.create(c); }

    @PutMapping("/{id}")
    public Course update(@PathVariable int id, @Valid @RequestBody Course c) { 
        return s.update(id, c); 
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        return s.delete(id) ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
