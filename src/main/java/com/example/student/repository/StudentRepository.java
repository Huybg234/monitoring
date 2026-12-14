package com.example.student.repository;

import com.example.student.entity.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentCode(String studentCode);

    Optional<Student> findByEmail(String email);

    @Query("""
            SELECT s FROM Student s
            WHERE LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(s.fullName)    LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(s.className)   LIKE LOWER(CONCAT('%', :keyword, '%'))
            ORDER BY s.id
            """)
    List<Student> search(String keyword);
}
