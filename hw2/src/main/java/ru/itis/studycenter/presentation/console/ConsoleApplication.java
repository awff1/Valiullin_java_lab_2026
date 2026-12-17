package ru.itis.studycenter.presentation.console;

import ru.itis.studycenter.application.facade.StudyCenterFacade;
import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.PlannedCourse;
import ru.itis.studycenter.domain.model.Student;

import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {
    private final StudyCenterFacade facade;
    private final Scanner scanner;

    public ConsoleApplication(StudyCenterFacade facade, Scanner scanner) {
        this.facade = facade;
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
                return facade.login(scanner.nextLine());
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void showCourses() {
        System.out.println("Доступные курсы:");
        for (Course course : facade.getAllCourses()) {
            System.out.println("  " + course);
        }
    }

    private void addCourse(Student student) {
        showCourses();
        System.out.print("Введите номер курса: ");
        String input = scanner.nextLine().trim();
        try {
            Integer courseId = Integer.parseInt(input);
            Course course = facade.addCourseToPlan(student.getEmail(), courseId);
            System.out.println("Курс «" + course.getTitle() + "» добавлен в план");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести число, а не «" + input + "»");
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showPlan(Student student) {
        List<PlannedCourse> plan = facade.getStudentPlan(student.getEmail());
        if (plan.isEmpty()) {
            System.out.println("Ваш план обучения пока пуст");
            return;
        }
        System.out.println("Ваш план обучения:");
        for (PlannedCourse plannedCourse : plan) {
            System.out.println("  " + plannedCourse);
        }
    }
}
