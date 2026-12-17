package ru.itis.studycenter.service.exceptions;

public class CourseAlreadyInPlanException extends RuntimeException {
    public CourseAlreadyInPlanException(String message) {
        super(message);
    }
}
