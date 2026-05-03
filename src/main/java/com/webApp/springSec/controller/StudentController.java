package com.webApp.springSec.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.webApp.springSec.model.Student;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class StudentController {

    private List<Student> students= new ArrayList<>(List.of(
        new Student(1,"siri", 92),
        new Student(2, "nani",91)
    ));

    //we have to send a bearer token instead of basicauth(username or password)
    @GetMapping("/students")
    public List<Student>getStudents(){
        return students;
    }

    //csrf token 
    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");

    }

    //for this we have to send bearer token and then body of type student
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }

}
