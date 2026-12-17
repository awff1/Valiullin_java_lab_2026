package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.application.exception.NotFoundException;
import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.repository.StudentRepository;

public class LoginStudentUseCase {
    private final StudentRepository studentRepository;

    public LoginStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student execute(String email) {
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
