package com.example.reg.repository;

import com.example.reg.model.Student;
import java.util.HashMap;
import java.util.Map;
public class InMemoryStudentRepository implements StudentRepository {
    private final Map<String, Student> store = new HashMap<>();
    private Student current;

    public InMemoryStudentRepository() {
        switchCurrentStudent("650001", "Demo Student");
    }

    @Override
    public Student getCurrentStudent() {
        return current;
    }

    @Override
    public void save(Student student) {
        store.put(student.getId(), student);
    }

    @Override
    public void switchCurrentStudent(String id, String name) {
        current = store.computeIfAbsent(id, k -> new Student(id, name));
    }
}
