package com.lakshman.securityDemo.controller;

import com.lakshman.securityDemo.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    List<Student> students = new  ArrayList<>(List.of(
            new Student(1,"Naveen",76),
            new Student(2,"Ashok",93),
            new Student(3,"Rama",89)
    ));
    @GetMapping()
    public List<Student> getStudent(){
        return students;
    }
    @PostMapping()
    public Student createStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
    @GetMapping("/token")
    public CsrfToken getCrsfToken(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_fcsrf");
    }
    /**
     * If we are using post,put,delete in Security we need CRSF Token
     * X-CSRF-Token
     * **/

}
