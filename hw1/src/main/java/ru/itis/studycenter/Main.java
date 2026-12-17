package ru.itis.studycenter;

import ru.itis.studycenter.repository.CourseRepository;
import ru.itis.studycenter.repository.CourseRepositoryInMemoryImpl;
import ru.itis.studycenter.repository.StudentRepository;
import ru.itis.studycenter.repository.StudentRepositoryInMemoryImpl;
import ru.itis.studycenter.repository.StudyPlanRepository;
import ru.itis.studycenter.repository.StudyPlanRepositoryInMemoryImpl;
import ru.itis.studycenter.service.StudyPlanService;
import ru.itis.studycenter.view.ConsoleView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepositoryInMemoryImpl();
        CourseRepository courseRepository = new CourseRepositoryInMemoryImpl();
        StudyPlanRepository studyPlanRepository = new StudyPlanRepositoryInMemoryImpl();

        StudyPlanService studyPlanService =
                new StudyPlanService(studentRepository, courseRepository, studyPlanRepository);

        ConsoleView view = new ConsoleView(studyPlanService, new Scanner(System.in));
        view.run();
    }
}
