package com.example.student_management_sys.controllers;

import com.example.student_management_sys.model.studentmode;
import com.example.student_management_sys.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @GetMapping("/students")
    public List<studentmode> getStudents(){
        return service.getStudents();
    }
    @PatchMapping("/update/{id}")
    public studentmode updateStudent(@PathVariable String id,@RequestBody studentmode student){
        return service.updateStudent(id,student);
    }
    @DeleteMapping("/delete/{id}")
    public  studentmode deleteStudent(@PathVariable String id){
        return service.deleteStudent(id);
    }

}
