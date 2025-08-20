package com.example.studentcrud.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    private int rollno;
    private String name;
    private String gender;
    private String skills;


}
