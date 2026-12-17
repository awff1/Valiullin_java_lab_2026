package ru.itis.studycenter;

import ru.itis.studycenter.config.ApplicationConfig;

public class Main {
    public static void main(String[] args) {
        new ApplicationConfig().build().run();
    }
}
