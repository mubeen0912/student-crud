package com.example.studentcrud.Service;

import com.example.studentcrud.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class Studentservice {
    List<Student> students = new ArrayList<Student>(
            Arrays.asList(
                    new Student(46,"Mohamed Mubeen","Male","Java"),
                    new Student(41,"Mary Joshiny","Female","python")
            )
    );

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getstudents() {
        return students;
    }

    public Student getstudentsbyid(int rollno) {

        int index =0;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollno() == rollno) {
                index = i;
            }
        }
        return students.get(index);
    }
    }
