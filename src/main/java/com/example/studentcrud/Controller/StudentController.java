package com.example.studentcrud.Controller;

import com.example.studentcrud.Model.Student;
import com.example.studentcrud.Service.Studentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    Studentservice studentservice;

    @GetMapping("students")
    public List<Student> getstudentdetails(){
        return studentservice.getstudents();
    }

    @GetMapping("students/{rollno}")
    public Student getstudentdetails(@PathVariable("rollno") int rollno){
        return studentservice.getstudentsbyid(rollno);
    }

    // postmapping is not done compleletly.
    @PostMapping("students")
    public String addstudent(@RequestBody Student student){
        studentservice.addStudent(student);
        return "Succes";
    }
}
