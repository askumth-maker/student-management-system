package com.ashish.studentmanagementsystem.repository;

import com.ashish.studentmanagementsystem.entity.Course;
import com.ashish.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameContaining(String name);

    List<Student> findByNameContainingIgnoreCaseAndAge(
            String name,
            int age
    );
}

