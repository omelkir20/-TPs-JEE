package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    List<Student> findByDepartmentIgnoreCase(String department);
    List<Student> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String first, String last);
    List<Student> findByGpaGreaterThanEqual(Double minGpa);

    @Query("SELECT DISTINCT s.department FROM Student s WHERE s.department IS NOT NULL")
    List<String> findAllDepartments();
}
