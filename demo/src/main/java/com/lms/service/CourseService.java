package com.lms.service;

import com.lms.model.Course;
import com.lms.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    /* ================= CREATE COURSE ================= */

    public Course createCourse(Course course){

        return courseRepository.save(course);
    }

    /* ================= GET ALL COURSES ================= */

    public List<Course> getAllCourses(){

        return courseRepository.findAll();
    }

    /* ================= DELETE COURSE ================= */

    public void deleteCourse(Long id){

        courseRepository.deleteById(id);
    }
}