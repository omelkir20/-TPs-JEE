package com.example.studentmanagement.service;

import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student createStudent(Student student) { return repository.save(student); }

    public Student updateStudent(Long id, Student details) {
        Student s = getStudentById(id);
        s.setFirstName(details.getFirstName());
        s.setLastName(details.getLastName());
        s.setEmail(details.getEmail());
        s.setDepartment(details.getDepartment());
        s.setEnrollmentYear(details.getEnrollmentYear());
        s.setGpa(details.getGpa());
        return repository.save(s);
    }

    public void deleteStudent(Long id) {
        getStudentById(id);
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Student> getStudentsByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    @Transactional(readOnly = true)
    public List<Student> searchStudents(String query) {
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query);
    }
}
