package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.entities.StudyPlanEntry;
import ru.itis.studycenter.repository.CourseRepository;
import ru.itis.studycenter.repository.StudentRepository;
import ru.itis.studycenter.repository.StudyPlanRepository;
import ru.itis.studycenter.service.exceptions.CourseAlreadyInPlanException;
import ru.itis.studycenter.service.exceptions.NotFoundException;

import java.time.LocalDateTime;
import java.util.List;

public class StudyPlanService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudyPlanRepository studyPlanRepository;

    public StudyPlanService(StudentRepository studentRepository,
                            CourseRepository courseRepository,
                            StudyPlanRepository studyPlanRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    public Student login(String email) {
        return findStudent(email);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public StudyPlanEntry addCourseToPlan(String studentEmail, Integer courseId) {
        Student student = findStudent(studentEmail);

        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new NotFoundException("Курс с id " + courseId + " не найден");
        }

        if (studyPlanRepository.exists(student, course)) {
            throw new CourseAlreadyInPlanException(
                    "Курс «" + course.getTitle() + "» уже есть в вашем плане");
        }

        StudyPlanEntry entry = new StudyPlanEntry(student, course, LocalDateTime.now());
        studyPlanRepository.save(entry);
        return entry;
    }

    public List<StudyPlanEntry> getStudentPlan(String studentEmail) {
        Student student = findStudent(studentEmail);
        return studyPlanRepository.findByStudent(student);
    }

    private Student findStudent(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email не может быть пустым");
        }
        Student student = studentRepository.findByEmail(email.trim());
        if (student == null) {
            throw new NotFoundException("Студент с email " + email.trim() + " не найден");
        }
        return student;
    }
}
