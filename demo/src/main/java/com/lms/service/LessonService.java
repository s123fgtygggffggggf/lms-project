package com.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lms.model.Lesson;
import com.lms.repository.LessonRepository;

@Service
public class LessonService {

    @Autowired
    private LessonRepository lessonRepository;

    // Add Lesson
    public Lesson addLesson(Lesson lesson) {

        return lessonRepository.save(lesson);
    }

    // Get Lessons By Course
    public List<Lesson> getLessonsByCourse(Long courseId) {

        return lessonRepository.findByCourseId(courseId);
    }

    // Get Lesson By Id
    public Lesson getLessonById(Long id) {

        return lessonRepository.findById(id).orElse(null);
    }

    // Delete Lesson
    public void deleteLesson(Long id) {

        lessonRepository.deleteById(id);
    }
}