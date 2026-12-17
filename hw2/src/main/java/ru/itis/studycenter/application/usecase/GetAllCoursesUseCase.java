package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.repository.CourseRepository;

import java.util.List;

public class GetAllCoursesUseCase {
    private final CourseRepository courseRepository;

    public GetAllCoursesUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute() {
        return courseRepository.findAll();
    }
}
