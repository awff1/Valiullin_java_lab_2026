package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Student;

import java.util.HashMap;
import java.util.Map;

public class StudentRepositoryInMemoryImpl implements StudentRepository {
    private final Map<String, Student> studentsByEmail = new HashMap<>();

    public StudentRepositoryInMemoryImpl() {
        save(new Student(1, "Иван Иванов", "ivan@itis.ru"));
        save(new Student(2, "Анна Петрова", "anna@itis.ru"));
        save(new Student(3, "Тимур Сафин", "timur@itis.ru"));
    }

    private void save(Student student) {
        studentsByEmail.put(student.getEmail().toLowerCase(), student);
    }

    @Override
    public Student findByEmail(String email) {
        return studentsByEmail.get(email.toLowerCase());
    }
}
