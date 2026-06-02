package com.re.exercise_04.repository;

import com.re.exercise_04.entity.LessonVideo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
}
