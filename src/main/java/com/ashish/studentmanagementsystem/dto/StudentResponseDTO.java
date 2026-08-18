package com.ashish.studentmanagementsystem.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String course;

}
