package ru.itis.studycenter.domain.repository;

import ru.itis.studycenter.domain.model.Course;

import java.util.List;

public interface CourseRepository {
    List<Course> findAll();

    /**
     * @return курс или null, если не найден
     */
    Course findById(Integer id);
}
