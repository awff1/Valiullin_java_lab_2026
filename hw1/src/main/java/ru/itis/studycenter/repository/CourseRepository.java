package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Course;

import java.util.List;

public interface CourseRepository {
    List<Course> findAll();

    /**
     * @return курс или null, если не найден
     */
    Course findById(Integer id);
}
