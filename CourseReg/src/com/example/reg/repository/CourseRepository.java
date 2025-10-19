package com.example.reg.repository;

import com.example.reg.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    List<Course> findAll();
    Optional<Course> findByCode(String code);
}