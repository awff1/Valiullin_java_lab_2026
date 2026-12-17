package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.repository.CourseRepository;

import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryInMemory implements CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public CourseRepositoryInMemory() {
        courses.add(new Course(1, "Java Core", "основы языка, ООП, коллекции"));
        courses.add(new Course(2, "Базы данных", "SQL, JDBC, PostgreSQL"));
        courses.add(new Course(3, "Spring Framework", "IoC, DI, Spring JDBC"));
        courses.add(new Course(4, "Алгоритмы", "сортировки, графы, динамическое программирование"));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    @Override
    public Course findById(Integer id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }
}
