package com.lms.service;

import com.lms.model.Course;
import com.lms.model.Enrollment;
import com.lms.repository.CourseRepository;
import com.lms.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // Enroll student
    public Enrollment enrollStudent(Enrollment enrollment){
        return enrollmentRepository.save(enrollment);
    }

    // Get courses (title + description)
    public List<Course> getCoursesByStudent(Long studentId){

        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);

        List<Course> courses = new ArrayList<>();

        for(Enrollment e : enrollments){

            Course course = courseRepository.findById(e.getCourseId()).orElse(null);

            if(course != null){
                courses.add(course);
            }
        }

        return courses;
    }
}