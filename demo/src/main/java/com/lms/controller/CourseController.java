package com.lms.controller;

import com.lms.model.Course;
import com.lms.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    /* ================= ADD COURSE ================= */

    @PostMapping
    public Course createCourse(@RequestBody Course course){

        return courseService.createCourse(course);
    }

    /* ================= GET ALL COURSES ================= */

    @GetMapping
    public List<Course> getAllCourses(){

        return courseService.getAllCourses();
    }

    /* ================= DELETE COURSE ================= */

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id){

        courseService.deleteCourse(id);

        return "Course Deleted Successfully";
    }
}