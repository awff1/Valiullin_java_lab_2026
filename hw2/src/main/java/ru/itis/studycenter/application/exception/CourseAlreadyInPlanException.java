package ru.itis.studycenter.application.exception;

public class CourseAlreadyInPlanException extends RuntimeException {
    public CourseAlreadyInPlanException(String message) {
        super(message);
    }
}
