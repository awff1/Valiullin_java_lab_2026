package ru.itis.studycenter.application.facade;

import ru.itis.studycenter.application.usecase.AddCourseToPlanUseCase;
import ru.itis.studycenter.application.usecase.GetAllCoursesUseCase;
import ru.itis.studycenter.application.usecase.GetStudentPlanUseCase;
import ru.itis.studycenter.application.usecase.LoginStudentUseCase;
import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.PlannedCourse;
import ru.itis.studycenter.domain.model.Student;

import java.util.List;

public class StudyCenterFacade {
    private final LoginStudentUseCase loginStudentUseCase;
    private final GetAllCoursesUseCase getAllCoursesUseCase;
    private final AddCourseToPlanUseCase addCourseToPlanUseCase;
    private final GetStudentPlanUseCase getStudentPlanUseCase;

    public StudyCenterFacade(LoginStudentUseCase loginStudentUseCase,
                             GetAllCoursesUseCase getAllCoursesUseCase,
                             AddCourseToPlanUseCase addCourseToPlanUseCase,
                             GetStudentPlanUseCase getStudentPlanUseCase) {
        this.loginStudentUseCase = loginStudentUseCase;
        this.getAllCoursesUseCase = getAllCoursesUseCase;
        this.addCourseToPlanUseCase = addCourseToPlanUseCase;
        this.getStudentPlanUseCase = getStudentPlanUseCase;
    }

    public Student login(String email) {
        return loginStudentUseCase.execute(email);
    }

    public List<Course> getAllCourses() {
        return getAllCoursesUseCase.execute();
    }

    public Course addCourseToPlan(String studentEmail, Integer courseId) {
        return addCourseToPlanUseCase.execute(studentEmail, courseId);
    }

    public List<PlannedCourse> getStudentPlan(String studentEmail) {
        return getStudentPlanUseCase.execute(studentEmail);
    }
}
