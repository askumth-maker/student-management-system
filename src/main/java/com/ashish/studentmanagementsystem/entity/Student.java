package com.ashish.studentmanagementsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
    @Table(name = "students")
    public class Student {

        @Setter
        @Getter
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Setter
        @Getter
        @NotBlank(message = "Name cannot be empty")
        @Size(min = 3, max = 50, message = "Name must contain 3 to 50 characters")
        private String name;

        @Getter
        @Setter
        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Please enter a valid email")
        private String email;

        @Getter
        @Setter
        @NotNull(message = "Age is required")
        @Min(value = 18, message = "Age must be at least 18")
        @Max(value = 100, message = "Age cannot exceed 100")
        private Integer age;


        @ManyToOne
        @JoinColumn(name = "course_id")
        private Course course;



        public Student() {
        }

        public Student(Long id, String name, String email, Course course, int age) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.course = course;
            this.age = age;
        }

            public Course getCourse() {
            return course;
        }

        public void setCourse(Course course) {
            this.course = course;
        }

}
