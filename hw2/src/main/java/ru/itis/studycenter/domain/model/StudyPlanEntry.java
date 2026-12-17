package ru.itis.studycenter.domain.model;

import java.time.LocalDateTime;

/**
 * Запись плана обучения: строка таблицы study_plan(student_email, course_id, created_at).
 */
public class StudyPlanEntry {
    private final String studentEmail;
    private final Integer courseId;
    private final LocalDateTime createdAt;

    public StudyPlanEntry(String studentEmail, Integer courseId, LocalDateTime createdAt) {
        this.studentEmail = studentEmail;
        this.courseId = courseId;
        this.createdAt = createdAt;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "StudyPlanEntry{" + studentEmail + ", courseId=" + courseId + ", " + createdAt + "}";
    }
}
