package com.lms.service;

import com.lms.model.Progress;
import com.lms.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgressService {

    @Autowired
    private ProgressRepository progressRepository;

    public Progress markCompleted(Long userId, Long courseId, Long lessonId) {

        // avoid duplicate
        if (progressRepository.existsByUserIdAndLessonId(userId, lessonId)) {
            throw new RuntimeException("Already completed");
        }

        Progress progress = new Progress();
        progress.setUserId(userId);
        progress.setCourseId(courseId);
        progress.setLessonId(lessonId);
        progress.setCompleted(true);

        return progressRepository.save(progress);
    }

    public List<Progress> getProgress(Long userId, Long courseId) {
        return progressRepository.findByUserIdAndCourseId(userId, courseId);
    }
}