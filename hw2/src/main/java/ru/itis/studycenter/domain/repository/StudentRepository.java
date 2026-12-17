package ru.itis.studycenter.domain.repository;

import ru.itis.studycenter.domain.model.Student;

public interface StudentRepository {
    /**
     * @return студент или null, если не найден
     */
    Student findByEmail(String email);
}
