package com.lms.controller;

import com.lms.model.Progress;
import com.lms.service.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/progress")
public class ProgressController {

    @Autowired
    private ProgressService progressService;

    // =========================
    // MARK LESSON COMPLETE
    // =========================
    @PostMapping("/complete")
    public Progress completeLesson(
            @RequestParam Long userId,
            @RequestParam Long courseId,
            @RequestParam Long lessonId
    ) {
        return progressService.markCompleted(userId, courseId, lessonId);
    }

    // =========================
    // GET PROGRESS
    // =========================
    @GetMapping("/user/{userId}/course/{courseId}")
    public List<Progress> getProgress(
            @PathVariable Long userId,
            @PathVariable Long courseId
    ) {
        return progressService.getProgress(userId, courseId);
    }
}