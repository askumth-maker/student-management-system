package com.ashish.studentmanagementsystem.controller;

import com.ashish.studentmanagementsystem.dto.CourseRequestDTO;
import com.ashish.studentmanagementsystem.dto.CourseResponseDTO;
import com.ashish.studentmanagementsystem.entity.Course;
import com.ashish.studentmanagementsystem.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseResponseDTO> saveCourse(
            @RequestBody CourseRequestDTO request) {

        CourseResponseDTO savedCourse =
                courseService.saveCourse(request);

        return ResponseEntity.ok(savedCourse);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {

        return ResponseEntity.ok(
                courseService.getAllCourses()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> getCourseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                courseService.getCourseById(id)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Long id) {

        courseService.deleteCourse(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseRequestDTO request) {

        return ResponseEntity.ok(
                courseService.updateCourse(id, request)
        );
    }
}