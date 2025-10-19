package com.example.reg.repository;

import com.example.reg.model.Course;
import java.util.*;

public class InMemoryCourseRepository implements CourseRepository {
    private final List<Course> courses;

    public InMemoryCourseRepository() {
        courses = new ArrayList<>();
        courses.add(new Course("CS101", "Intro to CS", "MON/WED", "09:00-10:30", 3));
        courses.add(new Course("CS102", "Data Structures", "TUE/THU", "10:00-11:30", 3));
        courses.add(new Course("CS201", "OOP", "MON/WED", "10:30-12:00", 3));
        courses.add(new Course("MA101", "Calculus I", "TUE/THU", "09:00-10:30", 3));
        courses.add(new Course("EN101", "Academic Writing", "FRI", "13:00-15:00", 2));
        courses.add(new Course("EE120", "Digital Logic", "MON/WED", "13:00-14:30", 3));
    }

    @Override
    public List<Course> findAll() {
        return Collections.unmodifiableList(courses);
    }

    @Override
    public Optional<Course> findByCode(String code) {
        return courses.stream().filter(c -> c.getCode().equalsIgnoreCase(code)).findFirst();
    }
}