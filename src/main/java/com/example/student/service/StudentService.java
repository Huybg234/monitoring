package com.example.student.service;

import com.example.student.dto.StudentRequest;
import com.example.student.entity.Student;
import com.example.student.exception.DuplicateStudentException;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> findAll(String keyword) {
        return repository.search(keyword.trim());
    }

    public Student findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Transactional
    public Student create(StudentRequest request) {
        return save(new Student(), request);
    }

    @Transactional
    public Student update(Long id, StudentRequest request) {
        return save(findById(id), request);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }

    private Student save(Student student, StudentRequest request) {
        checkDuplicate(student.getId(), request);
        student.setStudentCode(request.studentCode());
        student.setFullName(request.fullName());
        student.setDateOfBirth(request.dateOfBirth());
        student.setGender(request.gender());
        student.setClassName(request.className());
        student.setEmail(request.email());
        student.setPhone(request.phone());
        return repository.save(student);
    }

    /** Mã và email không được trùng với sinh viên khác (khi sửa thì bỏ qua chính nó). */
    private void checkDuplicate(Long currentId, StudentRequest request) {
        repository.findByStudentCode(request.studentCode())
                .filter(other -> !other.getId().equals(currentId))
                .ifPresent(other -> {
                    throw new DuplicateStudentException("Mã sinh viên đã tồn tại: " + request.studentCode());
                });
        if (request.email() != null) {
            repository.findByEmail(request.email())
                    .filter(other -> !other.getId().equals(currentId))
                    .ifPresent(other -> {
                        throw new DuplicateStudentException("Email đã tồn tại: " + request.email());
                    });
        }
    }
}
