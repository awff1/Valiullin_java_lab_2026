package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.PlannedCourse;
import ru.itis.studycenter.domain.model.StudyPlanEntry;
import ru.itis.studycenter.domain.repository.CourseRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.util.ArrayList;
import java.util.List;

public class GetStudentPlanUseCase {
    private final CourseRepository courseRepository;
    private final StudyPlanRepository studyPlanRepository;

    public GetStudentPlanUseCase(CourseRepository courseRepository,
                                 StudyPlanRepository studyPlanRepository) {
        this.courseRepository = courseRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    public List<PlannedCourse> execute(String studentEmail) {
        List<PlannedCourse> result = new ArrayList<>();
        for (StudyPlanEntry entry : studyPlanRepository.findByStudentEmail(studentEmail)) {
            Course course = courseRepository.findById(entry.getCourseId());
            if (course != null) {
                result.add(new PlannedCourse(course, entry.getCreatedAt()));
            }
        }
        return result;
    }
}
