package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.repository.StudentRepository;

import java.util.HashMap;
import java.util.Map;

public class StudentRepositoryInMemory implements StudentRepository {
    private final Map<String, Student> studentsByEmail = new HashMap<>();

    public StudentRepositoryInMemory() {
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
