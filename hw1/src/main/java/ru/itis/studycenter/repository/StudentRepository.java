package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Student;

public interface StudentRepository {
    /**
     * @return студент или null, если не найден
     */
    Student findByEmail(String email);
}
