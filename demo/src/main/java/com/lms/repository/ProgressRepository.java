package com.lms.repository;

import com.lms.model.Progress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgressRepository extends JpaRepository<Progress, Long> {

    List<Progress> findByUserIdAndCourseId(Long userId, Long courseId);

    boolean existsByUserIdAndLessonId(Long userId, Long lessonId);
}
