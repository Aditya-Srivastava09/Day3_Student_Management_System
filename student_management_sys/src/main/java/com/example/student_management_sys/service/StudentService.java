package com.example.student_management_sys.service;

import com.example.student_management_sys.model.studentmode;
import com.example.student_management_sys.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private  StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // create
    public studentmode addStudent(studentmode student){
        return repository.save(student);
    }
}
