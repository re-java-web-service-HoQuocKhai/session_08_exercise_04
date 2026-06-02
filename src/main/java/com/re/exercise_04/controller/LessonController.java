package com.re.exercise_04.controller;

import com.re.exercise_04.service.LessonService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/lessons")
@Validated // Bắt buộc để kích hoạt Validation cho @RequestParam
public class LessonController {

    @Autowired
    private LessonService lessonService;

    @GetMapping("/watch")
    public ResponseEntity<?> watchLesson(
            @RequestHeader("X-User") String username,
            @RequestParam("lessonId") @Min(value = 1, message = "ID bài giảng phải lớn hơn hoặc bằng 1") Long lessonId) {
            
        // Gọi Service, không cần lo try-catch
        String videoUrl = lessonService.watchLesson(lessonId, username);
        
        return ResponseEntity.ok(Map.of("videoUrl", videoUrl));
    }
}
