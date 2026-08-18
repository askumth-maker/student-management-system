package com.ashish.studentmanagementsystem.service;

import com.ashish.studentmanagementsystem.dto.StudentRequestDTO;
import com.ashish.studentmanagementsystem.entity.Course;
import com.ashish.studentmanagementsystem.entity.Student;
import com.ashish.studentmanagementsystem.repository.CourseRepository;
import com.ashish.studentmanagementsystem.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.ashish.studentmanagementsystem.dto.StudentResponseDTO;
import com.ashish.studentmanagementsystem.exception.StudentNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import com.ashish.studentmanagementsystem.exception.CourseNotFoundException;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    private final CourseRepository courseRepository;

    public List<StudentResponseDTO> searchByNameAndAge(
            String name,
            int age) {

        List<Student> students =
                studentRepository
                        .findByNameContainingIgnoreCaseAndAge(name, age);

        return students.stream()
                .map(student ->
                        modelMapper.map(
                                student,
                                StudentResponseDTO.class
                        )
                )
                .toList();
    }

    public List<StudentResponseDTO> searchByName(String name) {

        List<Student> students = studentRepository.findByNameContaining(name);

        return students.stream()
                .map(student -> modelMapper.map(student, StudentResponseDTO.class))
                .toList();
    }


    public StudentResponseDTO saveStudent(StudentRequestDTO request) {

        log.info("Received request to save student with email: {}", request.getEmail());

        Course course = courseRepository.findByName(request.getCourse())
                .orElseThrow(() -> new CourseNotFoundException(
                        "Course not found: " + request.getCourse()
                ));

        Student student = modelMapper.map(request, Student.class);

        student.setCourse(course);

        Student savedStudent = studentRepository.save(student);

        log.info("Student saved successfully with ID: {}", savedStudent.getId());

        return modelMapper.map(savedStudent, StudentResponseDTO.class);

    }

    public Page<StudentResponseDTO> getAllStudents(int page , int size , String sortBy, String direction) {

        log.info("Fetching all students from database");

        if (!sortBy.equals("name")
                && !sortBy.equals("email")
                && !sortBy.equals("age")) {

            throw new IllegalArgumentException("Invalid sort field: " + sortBy);
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {

            throw new IllegalArgumentException(
                    "Invalid sort direction: " + direction
            );
        }

        Sort sort;

        if (direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(sortBy).descending();
        } else {
            sort = Sort.by(sortBy).ascending();
        }

        Pageable pageable = PageRequest.of(page, size , sort);

        Page<Student> studentpage =  studentRepository.findAll(pageable);

        return studentpage.map(student -> modelMapper.map(student , StudentResponseDTO.class));
    }

    public Student getStudentById(Long id) {

        log.info("Fetching student with ID: {}", id);

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id : " + id
                        ));
    }

    public StudentResponseDTO updateStudent(
            Long id,
            StudentRequestDTO request) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id
                        )
                );

        Course course = courseRepository.findByName(request.getCourse())
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found: " + request.getCourse()
                        )
                );

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setAge(request.getAge());
        student.setCourse(course);

        Student updatedStudent =
                studentRepository.save(student);

        return modelMapper.map(
                updatedStudent,
                StudentResponseDTO.class
        );
    }
}