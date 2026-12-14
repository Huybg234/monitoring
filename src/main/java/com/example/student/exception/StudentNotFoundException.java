package com.example.student.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) {
        super("Không tìm thấy sinh viên có id = " + id);
    }
}
