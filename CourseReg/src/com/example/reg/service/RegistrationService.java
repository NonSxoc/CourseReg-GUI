package com.example.reg.service;

import com.example.reg.model.Course;
import com.example.reg.model.Student;
import com.example.reg.repository.CourseRepository;
import com.example.reg.repository.StudentRepository;
import java.time.LocalTime;
import java.util.*;

public class RegistrationService {
    private final CourseRepository courseRepo;
    private final StudentRepository studentRepo;

    public static final int MAX_CREDITS = 18;

    public RegistrationService(CourseRepository courseRepo, StudentRepository studentRepo) {
        this.courseRepo = courseRepo;
        this.studentRepo = studentRepo;
    }

    public List<Course> getCatalog() {
        return courseRepo.findAll();
    }

    public List<Course> getMyCourses() {
        return studentRepo.getCurrentStudent().getRegisteredCourses();
    }

    public int getMyTotalCredits() {
        return studentRepo.getCurrentStudent().getTotalCredits();
    }

    public void addCourse(String courseCode) {
        Course course = courseRepo.findByCode(courseCode)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseCode));

        Student s = studentRepo.getCurrentStudent();

        // duplicate
        if (s.getRegisteredCourses().stream().anyMatch(c -> c.getCode().equalsIgnoreCase(course.getCode()))) {
            throw new IllegalStateException("Course already added: " + course.getCode());
        }

        // max credits
        int newTotal = s.getTotalCredits() + course.getCredits();
        if (newTotal > MAX_CREDITS) {
            throw new IllegalStateException("Exceed max credits (" + MAX_CREDITS + ")");
        }

        // time conflict
        for (Course taken : s.getRegisteredCourses()) {
            if (isConflict(taken, course)) {
                throw new IllegalStateException("Time conflict with " + taken.getCode());
            }
        }

        s.addCourse(course);
        studentRepo.save(s);
    }

    public void dropCourse(String courseCode) {
        Student s = studentRepo.getCurrentStudent();
        s.getRegisteredCourses().stream()
                .filter(c -> c.getCode().equalsIgnoreCase(courseCode))
                .findFirst()
                .ifPresent(s::removeCourse);
        studentRepo.save(s);
    }

    private boolean isConflict(Course a, Course b) {
        Set<String> daysA = new HashSet<>(Arrays.asList(a.getDays().toUpperCase().split("/")));
        Set<String> daysB = new HashSet<>(Arrays.asList(b.getDays().toUpperCase().split("/")));
        daysA.retainAll(daysB);
        if (daysA.isEmpty()) return false; 

        LocalTime[] tA = parseRange(a.getTime());
        LocalTime[] tB = parseRange(b.getTime());
        LocalTime aStart = tA[0], aEnd = tA[1];
        LocalTime bStart = tB[0], bEnd = tB[1];

        boolean overlap = !(aEnd.compareTo(bStart) <= 0 || bEnd.compareTo(aStart) <= 0);
        return overlap;
    }

    private LocalTime[] parseRange(String range) {
        String[] parts = range.trim().split("-");
        if (parts.length != 2) throw new IllegalArgumentException("Invalid time range: " + range);
        return new LocalTime[]{ LocalTime.parse(parts[0].trim()), LocalTime.parse(parts[1].trim()) };
    }
    
    public Student getCurrentStudent() { return studentRepo.getCurrentStudent(); }
   
}