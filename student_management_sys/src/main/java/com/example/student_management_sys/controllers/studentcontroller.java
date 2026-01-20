package com.example.student_management_sys.controllers;

import com.example.student_management_sys.model.studentmode;
import com.example.student_management_sys.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class studentcontroller {
    private final StudentService service;

    public studentcontroller(StudentService service) {
        this.service = service;
    }
    //create function api
    @PatchMapping("add-student/")
    public studentmode addStudent(@RequestBody studentmode student){
        return service.addStudent(student);
    }
}
