package com.example.hn_ks24_cntt2_caochithien_20052026.service;

import com.example.hn_ks24_cntt2_caochithien_20052026.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student createStudent(Student student);

    Student updateStudent(Long id, Student student);

    Student patchStudent(Long id, Student student);

    void deleteStudent(Long id);
}
