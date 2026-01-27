package com.example.student_management_sys.service;

import com.example.student_management_sys.model.studentmode;
import com.example.student_management_sys.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public studentmode addStudent(studentmode student){
        return repository.save(student);
    }

    public List<studentmode> getStudents(){
        return repository.findAll();
    }

    public studentmode updateStudent(String id, studentmode student){
        studentmode existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("no students found"));

        existingStudent.setAge(student.getAge());
        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());

        return repository.save(existingStudent);
    }

    public studentmode deleteStudent(String id){
        studentmode st = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("student not found"));

        repository.deleteById(id);
        return st;
    }
}
