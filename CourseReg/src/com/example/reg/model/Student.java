package com.example.reg.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
    private final String id;
    private final String name;
    private final List<Course> registeredCourses = new ArrayList<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public List<Course> getRegisteredCourses() {
        return Collections.unmodifiableList(registeredCourses);
    }

    public void addCourse(Course c) { registeredCourses.add(c); }
    public void removeCourse(Course c) { registeredCourses.remove(c); }

    public int getTotalCredits() {
        return registeredCourses.stream().mapToInt(Course::getCredits).sum();
    }
}