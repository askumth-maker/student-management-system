package com.ashish.studentmanagementsystem.service;

import com.ashish.studentmanagementsystem.dto.StudentResponseDTO;
import com.ashish.studentmanagementsystem.entity.Student;
import com.ashish.studentmanagementsystem.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void shouldReturnStudentWhenIdExists() {

        Student student = new Student();
        student.setId(1L);
        student.setName("Ashish");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student response = studentService.getStudentById(1L);

        assertEquals("Ashish", response.getName());
    }
}
