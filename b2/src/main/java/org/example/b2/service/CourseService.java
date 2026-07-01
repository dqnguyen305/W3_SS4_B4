package org.example.b2.service;

import org.example.b2.dto.CourseCreateRequest;
import org.example.b2.dto.CourseUpdateRequest;
import org.example.b2.model.Course;
import org.example.b2.model.Instructor;
import org.example.b2.repository.CourseRepository;
import org.example.b2.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public void createCourse(CourseCreateRequest req) {
        // Tìm kiếm giảng viên
        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + req.getInstructorId()));

        Course course = new Course();
        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor); // Thiết lập tham chiếu thực thể đối tượng
        course.setEnrollments(new ArrayList<>());

        courseRepository.save(course);
    }

    public void updateCourse(Long id, CourseUpdateRequest req) {
        // Tìm kiếm khóa học hiện tại
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với ID: " + id));

        // Tìm giảng viên mới (nếu có cập nhật giảng viên)
        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + req.getInstructorId()));

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);
    }
}