package com.lms.controller;

import com.lms.model.Lesson;
import com.lms.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/lessons")
public class LessonController {

    @Autowired
    private LessonService lessonService;

    // ===============================
    // 1. UPLOAD VIDEO + SAVE LESSON
    // ===============================
    @PostMapping("/upload")
    public Lesson uploadLesson(
            @RequestParam Long courseId,
            @RequestParam String title,
            @RequestParam MultipartFile videoFile
    ) throws IOException {

        if (videoFile.isEmpty()) {
            throw new RuntimeException("File is empty!");
        }

        String uploadDir = System.getProperty("user.dir") + "/uploads/videos/";

        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = videoFile.getOriginalFilename();

        File file = new File(uploadDir + fileName);
        videoFile.transferTo(file);

        Lesson lesson = new Lesson();
        lesson.setCourseId(courseId);
        lesson.setTitle(title);
        lesson.setVideoName(fileName);

        return lessonService.addLesson(lesson);
    }

    // ===============================
    // 2. GET LESSONS BY COURSE
    // ===============================
    @GetMapping("/course/{courseId}")
    public List<Lesson> getLessons(@PathVariable Long courseId) {
        return lessonService.getLessonsByCourse(courseId);
    }

    // ===============================
    // 3. PLAY VIDEO
    // ===============================
    @GetMapping("/video/{fileName}")
    public ResponseEntity<Resource> getVideo(@PathVariable String fileName) throws IOException {

        String path = System.getProperty("user.dir") + "/uploads/videos/" + fileName;

        File file = new File(path);

        if (!file.exists()) {
            throw new RuntimeException("File not found");
        }

        Resource resource = new UrlResource(file.toURI());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "video/mp4")
                .body(resource);
    }

    // ===============================
    // 4. DELETE LESSON + VIDEO
    // ===============================
    @DeleteMapping("/delete/{id}")
    public String deleteLesson(@PathVariable Long id) {

        Lesson lesson = lessonService.getLessonById(id);

        if (lesson == null) {
            return "Lesson not found";
        }

        // delete video file
        String path = System.getProperty("user.dir") + "/uploads/videos/" + lesson.getVideoName();
        File file = new File(path);

        if (file.exists()) {
            file.delete();
        }

        // delete from DB
        lessonService.deleteLesson(id);

        return "Lesson deleted successfully";
    }
}