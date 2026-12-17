package ru.itis.studycenter.entities;

import java.time.LocalDateTime;

/**
 * Запись в плане обучения: «студент — курс».
 */
public class StudyPlanEntry {
    private final Student student;
    private final Course course;
    private final LocalDateTime createdAt;

    public StudyPlanEntry(Student student, Course course, LocalDateTime createdAt) {
        this.student = student;
        this.course = course;
        this.createdAt = createdAt;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return course.getTitle() + " (добавлен " + createdAt.withNano(0) + ")";
    }
}
