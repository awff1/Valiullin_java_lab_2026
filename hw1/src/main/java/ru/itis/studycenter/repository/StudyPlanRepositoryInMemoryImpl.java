package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.entities.StudyPlanEntry;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryInMemoryImpl implements StudyPlanRepository {
    private final List<StudyPlanEntry> entries = new ArrayList<>();

    @Override
    public void save(StudyPlanEntry entry) {
        entries.add(entry);
    }

    @Override
    public List<StudyPlanEntry> findByStudent(Student student) {
        List<StudyPlanEntry> result = new ArrayList<>();
        for (StudyPlanEntry entry : entries) {
            if (entry.getStudent().equals(student)) {
                result.add(entry);
            }
        }
        return result;
    }

    @Override
    public boolean exists(Student student, Course course) {
        for (StudyPlanEntry entry : entries) {
            if (entry.getStudent().equals(student) && entry.getCourse().equals(course)) {
                return true;
            }
        }
        return false;
    }
}
