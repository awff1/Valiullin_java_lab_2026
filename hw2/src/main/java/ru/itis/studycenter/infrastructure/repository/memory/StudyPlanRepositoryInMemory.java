package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.StudyPlanEntry;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryInMemory implements StudyPlanRepository {
    private final List<StudyPlanEntry> entries = new ArrayList<>();

    @Override
    public void save(StudyPlanEntry entry) {
        entries.add(entry);
    }

    @Override
    public List<StudyPlanEntry> findByStudentEmail(String studentEmail) {
        List<StudyPlanEntry> result = new ArrayList<>();
        for (StudyPlanEntry entry : entries) {
            if (entry.getStudentEmail().equalsIgnoreCase(studentEmail)) {
                result.add(entry);
            }
        }
        return result;
    }

    @Override
    public boolean exists(String studentEmail, Integer courseId) {
        for (StudyPlanEntry entry : entries) {
            if (entry.getStudentEmail().equalsIgnoreCase(studentEmail)
                    && entry.getCourseId().equals(courseId)) {
                return true;
            }
        }
        return false;
    }
}
