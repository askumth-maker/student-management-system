package com.ashish.studentmanagementsystem.controller;

import com.ashish.studentmanagementsystem.dto.StudentRequestDTO;
import com.ashish.studentmanagementsystem.dto.StudentResponseDTO;
import com.ashish.studentmanagementsystem.entity.Student;
import com.ashish.studentmanagementsystem.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(
            summary = "Create a Student",
            description = "Creates a new student and stores it in the database."
    )

    @PostMapping
    public ResponseEntity<StudentResponseDTO> addStudent (@Valid @RequestBody StudentRequestDTO request){

        StudentResponseDTO savedStudent = studentService.saveStudent(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedStudent);
    }

    @Operation(
            summary = "Get All Students",
            description = "Fetches all students from the database."
    )

    @GetMapping
    public ResponseEntity<Page<StudentResponseDTO>> getAllStudents(

            @RequestParam(defaultValue = "0" ) int page ,
            @RequestParam(defaultValue = "5" ) int size ,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
            ) {

        return ResponseEntity.ok(
                studentService.getAllStudents(page, size , sortBy , direction)
        );
    }

    @Operation(
            summary = "Get Student by ID",
            description = "Fetches a student using the given ID."
    )

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {

        return studentService.getStudentById(id);

    }

    @GetMapping("/search")
    public ResponseEntity<List<StudentResponseDTO>> searchByName(
            @RequestParam String name) {

        return ResponseEntity.ok(
                studentService.searchByName(name)
        );
    }

    @GetMapping("/search/filter")
    public ResponseEntity<List<StudentResponseDTO>> searchByNameAndAge(
            @RequestParam String name,
            @RequestParam int age) {

        return ResponseEntity.ok(
                studentService.searchByNameAndAge(name, age)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequestDTO request) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, request)
        );
    }
}