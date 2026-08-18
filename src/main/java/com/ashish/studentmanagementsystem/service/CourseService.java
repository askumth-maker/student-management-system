package com.ashish.studentmanagementsystem.service;

import com.ashish.studentmanagementsystem.dto.CourseRequestDTO;
import com.ashish.studentmanagementsystem.dto.CourseResponseDTO;
import com.ashish.studentmanagementsystem.dto.StudentSummaryDTO;
import com.ashish.studentmanagementsystem.entity.Course;
import com.ashish.studentmanagementsystem.exception.CourseNotFoundException;
import com.ashish.studentmanagementsystem.repository.CourseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    public CourseResponseDTO saveCourse(CourseRequestDTO request) {

        Course course = modelMapper.map(request, Course.class);

        Course savedCourse = courseRepository.save(course);

        CourseResponseDTO response =
                modelMapper.map(savedCourse, CourseResponseDTO.class);

        List<StudentSummaryDTO> students =
                savedCourse.getStudents()
                        .stream()
                        .map(student ->
                                modelMapper.map(
                                        student,
                                        StudentSummaryDTO.class
                                )
                        )
                        .toList();

        response.setStudents(students);

        return response;
    }

    public List<Course> getAllCourses() {

        return courseRepository.findAll();
    }

    @Transactional
    public CourseResponseDTO getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: " + id
                        )
                );

        CourseResponseDTO response =
                modelMapper.map(course, CourseResponseDTO.class);

        List<StudentSummaryDTO> students =
                course.getStudents()
                        .stream()
                        .map(student ->
                                modelMapper.map(
                                        student,
                                        StudentSummaryDTO.class
                                )
                        )
                        .toList();

        response.setStudents(students);

        return response;
    }


    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: " + id
                        )
                );

        courseRepository.delete(course);
    }

    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: " + id
                        )
                );

        course.setName(request.getName());

        Course updatedCourse = courseRepository.save(course);

        return modelMapper.map(
                updatedCourse,
                CourseResponseDTO.class
        );
    }
}