package com.tianji.learning.task;

import com.tianji.learning.mapper.LearningLessonMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 定时任务：检查课表中的课程是否已过期，过期则更新状态为已过期（EXPIRED = 3）
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LessonExpireTask {

    private final LearningLessonMapper lessonMapper;

    /**
     * 每天凌晨 0 点执行一次，将所有 expire_time < NOW() 且 status 为未学习/学习中 的记录更新为已过期
     */
    @Scheduled(cron = "0 0 0 * * ?")
    public void updateExpiredLessons() {
        log.info("开始执行课程过期检查任务...");
        try {
            int count = lessonMapper.updateExpiredLessons();
            log.info("课程过期检查任务完成，共更新 {} 条记录", count);
        } catch (Exception e) {
            log.error("课程过期检查任务执行失败", e);
        }
    }
}
