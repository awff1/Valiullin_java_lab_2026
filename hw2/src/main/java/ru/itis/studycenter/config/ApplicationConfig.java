package ru.itis.studycenter.config;

import ru.itis.studycenter.application.facade.StudyCenterFacade;
import ru.itis.studycenter.application.usecase.AddCourseToPlanUseCase;
import ru.itis.studycenter.application.usecase.GetAllCoursesUseCase;
import ru.itis.studycenter.application.usecase.GetStudentPlanUseCase;
import ru.itis.studycenter.application.usecase.LoginStudentUseCase;
import ru.itis.studycenter.domain.repository.CourseRepository;
import ru.itis.studycenter.domain.repository.StudentRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;
import ru.itis.studycenter.infrastructure.repository.db.H2Database;
import ru.itis.studycenter.infrastructure.repository.db.StudyPlanRepositoryH2;
import ru.itis.studycenter.infrastructure.repository.memory.CourseRepositoryInMemory;
import ru.itis.studycenter.infrastructure.repository.memory.StudentRepositoryInMemory;
import ru.itis.studycenter.infrastructure.repository.memory.StudyPlanRepositoryInMemory;
import ru.itis.studycenter.presentation.console.ConsoleApplication;

import java.util.Scanner;

public class ApplicationConfig {

    public ConsoleApplication build() {
        StudentRepository studentRepository = new StudentRepositoryInMemory();
        CourseRepository courseRepository = new CourseRepositoryInMemory();

        // Хранение плана обучения: чтобы переключиться, поменяйте эту одну строку.
        StudyPlanRepository studyPlanRepository = new StudyPlanRepositoryH2(H2Database.getConnection());
        // StudyPlanRepository studyPlanRepository = new StudyPlanRepositoryInMemory();

        StudyCenterFacade facade = new StudyCenterFacade(
                new LoginStudentUseCase(studentRepository),
                new GetAllCoursesUseCase(courseRepository),
                new AddCourseToPlanUseCase(studentRepository, courseRepository, studyPlanRepository),
                new GetStudentPlanUseCase(courseRepository, studyPlanRepository)
        );

        return new ConsoleApplication(facade, new Scanner(System.in));
    }
}
