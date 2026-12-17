package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.application.exception.CourseAlreadyInPlanException;
import ru.itis.studycenter.application.exception.NotFoundException;
import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.model.StudyPlanEntry;
import ru.itis.studycenter.domain.repository.CourseRepository;
import ru.itis.studycenter.domain.repository.StudentRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.time.LocalDateTime;

public class AddCourseToPlanUseCase {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudyPlanRepository studyPlanRepository;

    public AddCourseToPlanUseCase(StudentRepository studentRepository,
                                  CourseRepository courseRepository,
                                  StudyPlanRepository studyPlanRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    public Course execute(String studentEmail, Integer courseId) {
        Student student = studentRepository.findByEmail(studentEmail);
        if (student == null) {
            throw new NotFoundException("Студент с email " + studentEmail + " не найден");
        }

        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new NotFoundException("Курс с id " + courseId + " не найден");
        }

        if (studyPlanRepository.exists(student.getEmail(), course.getId())) {
            throw new CourseAlreadyInPlanException(
                    "Курс «" + course.getTitle() + "» уже есть в вашем плане");
        }

        studyPlanRepository.save(new StudyPlanEntry(student.getEmail(), course.getId(), LocalDateTime.now()));
        return course;
    }
}
