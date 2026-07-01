package org.example.b2.controller;

import org.example.b2.dto.*;
import org.example.b2.service.CourseService;
import org.example.b2.service.InstructorService;
import org.example.b2.service.StudentEnrollmentService;
import org.example.b2.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class CourseSystemController {

    private final InstructorService instructorService;
    private final CourseService courseService;
    private final StudentService studentService;
    private final StudentEnrollmentService studentEnrollmentService;

    @Autowired
    public CourseSystemController(InstructorService instructorService,
                                  CourseService courseService,
                                  StudentService studentService,
                                  StudentEnrollmentService studentEnrollmentService) {
        this.instructorService = instructorService;
        this.courseService = courseService;
        this.studentService = studentService;
        this.studentEnrollmentService = studentEnrollmentService;
    }

    // 1. POST /instructors
    @PostMapping("/instructors")
    public ResponseEntity<ApiResponse<Void>> createInstructor(@RequestBody InstructorCreateRequest req) {
        instructorService.createInstructor(req);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .code(HttpStatus.CREATED.value())
                .message("Tạo giảng viên thành công!")
                .data(null)
                .build();
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. POST /courses
    @PostMapping("/courses")
    public ResponseEntity<ApiResponse<Void>> createCourse(@RequestBody CourseCreateRequest req) {
        courseService.createCourse(req);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .code(HttpStatus.CREATED.value())
                .message("Tạo khóa học thành công!")
                .data(null)
                .build();
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 3. PUT /courses/{id}
    @PutMapping("/courses/{id}")
    public ResponseEntity<ApiResponse<Void>> updateCourse(@PathVariable Long id, @RequestBody CourseUpdateRequest req) {
        courseService.updateCourse(id, req);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .code(HttpStatus.OK.value())
                .message("Cập nhật khóa học thành công!")
                .data(null)
                .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // 4. POST /students
    @PostMapping("/students")
    public ResponseEntity<ApiResponse<Void>> createStudent(@RequestBody StudentCreateRequest req) {
        studentService.createStudent(req);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .code(HttpStatus.CREATED.value())
                .message("Tạo học viên thành công!")
                .data(null)
                .build();
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 5. POST /students-enrollments
    @PostMapping("/students-enrollments")
    public ResponseEntity<ApiResponse<Void>> enrollStudent(@RequestBody EnrollmentRequest req) {
        studentEnrollmentService.enrollStudent(req.getStudentId(), req.getCourseId());
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .code(HttpStatus.OK.value())
                .message("Đăng ký học viên vào khóa học thành công!")
                .data(null)
                .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}