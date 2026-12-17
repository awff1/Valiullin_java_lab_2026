package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.entities.StudyPlanEntry;

import java.util.List;

public interface StudyPlanRepository {
    void save(StudyPlanEntry entry);

    List<StudyPlanEntry> findByStudent(Student student);

    boolean exists(Student student, Course course);
}
