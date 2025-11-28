package com.simpleproject.school_management.model;

import lombok.Data;

@Data
public class Student {
    private int studentId;
    private String name;
    private String dob;
    private String gender;
    private String grade;

}
