package com.example.studentportal.repository;

import com.example.studentportal.model.Student;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StudentRepository {
    private final Map<Long, Student> students = new LinkedHashMap<>();
    private long nextId = 1;

    public StudentRepository() {
        save(new Student(null, "Alice Johnson", "alice@example.com", 20, "Computer Science", "3.8"));
        save(new Student(null, "Bob Smith", "bob@example.com", 22, "Mathematics", "3.5"));
        save(new Student(null, "Carol White", "carol@example.com", 19, "Physics", "3.9"));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(nextId++);
        }
        students.put(student.getId(), student);
        return student;
    }

    public void deleteById(Long id) {
        students.remove(id);
    }
}
