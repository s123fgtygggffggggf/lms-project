package com.lms.controller;

import com.lms.model.Course;
import com.lms.model.Enrollment;
import com.lms.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // Enroll
    @PostMapping("/enroll")
    public Enrollment enrollStudent(@RequestBody Enrollment enrollment){
        return enrollmentService.enrollStudent(enrollment);
    }

    // Get enrolled courses (ONLY course details)
    @GetMapping("/student/{studentId}")
    public List<Course> getStudentCourses(@PathVariable Long studentId){
        return enrollmentService.getCoursesByStudent(studentId);
    }
}