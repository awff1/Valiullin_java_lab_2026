package ru.itis.studycenter.view;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.entities.StudyPlanEntry;
import ru.itis.studycenter.service.StudyPlanService;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final StudyPlanService service;
    private final Scanner scanner;

    public ConsoleView(StudyPlanService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void run() {
        Student student = login();
        if (student == null) {
            return;
        }
        System.out.println("Добро пожаловать, " + student.getName() + "!");

        while (true) {
            System.out.println();
            System.out.println("1 — список курсов");
            System.out.println("2 — добавить курс в план");
            System.out.println("3 — мой план обучения");
            System.out.println("0 — выход");
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                return;
            }
            switch (scanner.nextLine().trim()) {
                case "1" -> showCourses();
                case "2" -> addCourse(student);
                case "3" -> showPlan(student);
                case "0" -> {
                    System.out.println("До свидания!");
                    return;
                }
                default -> System.out.println("Нет такого пункта меню");
            }
        }
    }

    private Student login() {
        while (true) {
            System.out.print("Введите ваш email (например, ivan@itis.ru): ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            try {
                return service.login(scanner.nextLine());
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void showCourses() {
        System.out.println("Доступные курсы:");
        for (Course course : service.getAllCourses()) {
            System.out.println("  " + course);
        }
    }

    private void addCourse(Student student) {
        showCourses();
        System.out.print("Введите номер курса: ");
        String input = scanner.nextLine().trim();
        try {
            Integer courseId = Integer.parseInt(input);
            StudyPlanEntry entry = service.addCourseToPlan(student.getEmail(), courseId);
            System.out.println("Курс «" + entry.getCourse().getTitle() + "» добавлен в план");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести число, а не «" + input + "»");
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showPlan(Student student) {
        List<StudyPlanEntry> plan = service.getStudentPlan(student.getEmail());
        if (plan.isEmpty()) {
            System.out.println("Ваш план обучения пока пуст");
            return;
        }
        System.out.println("Ваш план обучения:");
        for (StudyPlanEntry entry : plan) {
            System.out.println("  " + entry);
        }
    }
}
