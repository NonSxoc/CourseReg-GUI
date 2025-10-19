package com.example.reg.repository;

import com.example.reg.model.Student;

public interface StudentRepository {
    Student getCurrentStudent();
    void save(Student student); 
    void switchCurrentStudent(String id, String name);
}