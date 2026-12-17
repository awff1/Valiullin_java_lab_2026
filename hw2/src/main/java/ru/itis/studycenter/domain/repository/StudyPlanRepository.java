package ru.itis.studycenter.domain.repository;

import ru.itis.studycenter.domain.model.StudyPlanEntry;

import java.util.List;

public interface StudyPlanRepository {
    void save(StudyPlanEntry entry);

    List<StudyPlanEntry> findByStudentEmail(String studentEmail);

    boolean exists(String studentEmail, Integer courseId);
}
