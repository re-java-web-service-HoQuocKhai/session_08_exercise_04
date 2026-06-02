package com.re.exercise_04.service;

import com.re.exercise_04.entity.LessonVideo;
import com.re.exercise_04.exception.AccessDeniedException;
import com.re.exercise_04.exception.ResourceNotFoundException;
import com.re.exercise_04.repository.LessonVideoRepository;
import com.re.exercise_04.repository.PurchaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LessonService {

    @Autowired
    private LessonVideoRepository lessonVideoRepository;

    @Autowired
    private PurchaseRepository purchaseRepository;

    public String watchLesson(Long lessonId, String username) {
        // 1. Kiểm tra video tồn tại
        LessonVideo video = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Bài giảng không tồn tại hoặc đã bị xóa."));

        // 2. Kiểm tra quyền truy cập (nếu video không miễn phí)
        if (!video.getIsFree()) {
            boolean hasPurchased = purchaseRepository.checkUserPurchasedCourse(username, video.getCourseId());
            if (!hasPurchased) {
                throw new AccessDeniedException("You have not purchased this course yet.");
            }
        }

        // Đủ điều kiện thì trả về link video
        return video.getVideoUrl();
    }
}
