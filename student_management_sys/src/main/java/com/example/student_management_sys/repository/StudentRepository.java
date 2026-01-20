package com.example.student_management_sys.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.student_management_sys.model.studentmode;


public interface StudentRepository  extends MongoRepository<studentmode,String> {






}
