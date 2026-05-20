package com.example.hn_ks24_cntt2_caochithien_20052026.service.impl;

import com.example.hn_ks24_cntt2_caochithien_20052026.entity.Student;
import com.example.hn_ks24_cntt2_caochithien_20052026.repository.StudentRepository;
import com.example.hn_ks24_cntt2_caochithien_20052026.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Không tìm thấy product với id = " + id));
    }

    @Override
    public Student createStudent(Student student) {
        student.setId(null);
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student product) {
        Student existingStudent = getStudentById(id);
        existingStudent.setFullName(product.getFullName());
        existingStudent.setEmail(product.getEmail());
        existingStudent.setGpa(product.getGpa());
        return studentRepository.save(existingStudent);
    }

    @Override
    public Student patchStudent(Long id, Student student) {
        Student existingStudent = getStudentById(id);
        if (student.getFullName() != null) {
            existingStudent.setFullName(student.getFullName());
        }
        if (student.getEmail() != null) {
            existingStudent.setEmail(student.getEmail());
        }
        if (student.getGpa() != null && student.getGpa() > 0) {
            existingStudent.setGpa(student.getGpa());
        }
        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        Student product = getStudentById(id);
        studentRepository.delete(product);
    }
}