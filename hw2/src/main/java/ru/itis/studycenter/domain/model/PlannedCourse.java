package ru.itis.studycenter.domain.model;

import java.time.LocalDateTime;

/**
 * Курс из плана студента вместе с датой добавления — то, что показываем пользователю.
 */
public class PlannedCourse {
    private final Course course;
    private final LocalDateTime addedAt;

    public PlannedCourse(Course course, LocalDateTime addedAt) {
        this.course = course;
        this.addedAt = addedAt;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    @Override
    public String toString() {
        return course.getTitle() + " (добавлен " + addedAt.withNano(0) + ")";
    }
}
