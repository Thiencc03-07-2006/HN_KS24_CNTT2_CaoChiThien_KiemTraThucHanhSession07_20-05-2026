package com.example.hn_ks24_cntt2_caochithien_20052026.controller;

import com.example.hn_ks24_cntt2_caochithien_20052026.dto.ApiDataResponse;
import com.example.hn_ks24_cntt2_caochithien_20052026.entity.Student;
import com.example.hn_ks24_cntt2_caochithien_20052026.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Student>>> getStudents() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách học sinh thành công!",
                service.getAllStudents(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Student>> getStudentById(@PathVariable Long stuId) {
        try {
            Student student = service.getStudentById(stuId);
            return ResponseEntity.ok(new ApiDataResponse<>(
                    true, "Tìm thấy học sinh " + stuId, student, HttpStatus.OK
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiDataResponse<>(
                    false, "Không tìm thấy học sinh " + stuId, null, HttpStatus.NOT_FOUND
            ));
        }
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Student>> insertStudent(@RequestBody Student student) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới học sinh " + student.getFullName() + " thành công!",
                service.createStudent(student),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Student>> updateStudent(@PathVariable Long stuId, @RequestBody Student student) {
        try {
            Student updated = service.updateStudent(stuId, student);
            return ResponseEntity.ok(new ApiDataResponse<>(
                    true, "Cập nhật học sinh " + stuId + " thành công!", updated, HttpStatus.OK
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiDataResponse<>(
                    false, "Không tìm thấy học sinh " + stuId, null, HttpStatus.NOT_FOUND
            ));
        }
    }

    @PatchMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Student>> updatePartialStudent(@RequestBody Student student, @PathVariable Long stuId) {
        try {
            Student updated = service.patchStudent(stuId, student);
            return ResponseEntity.ok(new ApiDataResponse<>(
                    true, "Cập nhật học sinh " + stuId + " thành công", updated, HttpStatus.OK
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiDataResponse<>(
                    false, "Không tìm thấy học sinh " + stuId, null, HttpStatus.NOT_FOUND
            ));
        }
    }
    @DeleteMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Object>> deleteStudent(@PathVariable Long stuId) {
        try {
            service.deleteStudent(stuId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new ApiDataResponse<>(
                    true, "Xóa học sinh " + stuId + " thành công!", null, HttpStatus.NO_CONTENT
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiDataResponse<>(
                    false, "Không tìm thấy học sinh " + stuId, null, HttpStatus.NOT_FOUND
            ));
        }
    }
}