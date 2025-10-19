package com.example.reg.model;

import java.util.Objects;

public class Course {
    private final String code;   
    private final String title;  
    private final String days;   
    private final String time;   
    private final int credits;

    public Course(String code, String title, String days, String time, int credits) {
        this.code = code;
        this.title = title;
        this.days = days;
        this.time = time;
        this.credits = credits;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public String getDays() { return days; }
    public String getTime() { return time; }
    public int getCredits() { return credits; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(code, course.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
