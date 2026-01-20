package com.example.student_management_sys.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class studentcontroller {
    @GetMapping("/")
    public String student(){
        return "hi there";
    }
}
