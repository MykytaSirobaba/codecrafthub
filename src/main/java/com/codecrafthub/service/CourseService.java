package com.codecrafthub.service;

import com.codecrafthub.model.Course;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final String FILE_PATH = "src/main/resources/courses.json";
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
    private List<Course> courses = new ArrayList<>();

    @PostConstruct
    public void init() {
        File file = new File(FILE_PATH);
        if (file.exists() && file.length() > 0) {
            try { courses = mapper.readValue(file, new TypeReference<List<Course>>() {}); }
            catch (IOException e) { e.printStackTrace(); }
        }
    }

    private void save() {
        try { mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), courses); }
        catch (IOException e) { throw new RuntimeException(e); }
    }

    public List<Course> getAll() { return courses; }

    public Optional<Course> getById(int id) {
        return courses.stream().filter(c -> c.getId() == id).findFirst();
    }

    public Course create(Course c) {
        c.setId(courses.stream().mapToInt(Course::getId).max().orElse(0) + 1);
        c.setCreatedAt(LocalDateTime.now());
        courses.add(c);
        save();
        return c;
    }

    public Course update(int id, Course n) {
        Course e = getById(id).orElseThrow(() -> new RuntimeException("Not found"));
        e.setName(n.getName()); e.setDescription(n.getDescription());
        e.setTargetDate(n.getTargetDate()); e.setStatus(n.getStatus());
        save(); return e;
    }

    public boolean delete(int id) {
        boolean r = courses.removeIf(c -> c.getId() == id);
        if (r) save();
        return r;
    }

    // НОВИЙ МЕТОД ДЛЯ СТАТИСТИКИ
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalCourses", courses.size());
        
        // Групування за статусом
        Map<String, Long> countsByStatus = courses.stream()
            .collect(Collectors.groupingBy(Course::getStatus, Collectors.counting()));
        
        stats.put("byStatus", countsByStatus);
        return stats;
    }
}
