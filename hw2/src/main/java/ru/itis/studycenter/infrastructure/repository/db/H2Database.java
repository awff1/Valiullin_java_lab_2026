package ru.itis.studycenter.infrastructure.repository.db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Открывает соединение с файловой базой H2 и создаёт таблицы из sql/schema.sql.
 */
public final class H2Database {
    private static final String URL = "jdbc:h2:file:./study_center";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String SCHEMA = "/sql/schema.sql";

    private H2Database() {
    }

    public static Connection getConnection() {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            initSchema(connection);
            return connection;
        } catch (SQLException e) {
            throw new IllegalStateException("Не удалось подключиться к базе H2: " + e.getMessage(), e);
        }
    }

    private static void initSchema(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute(readSchema());
        }
    }

    private static String readSchema() {
        try (InputStream in = H2Database.class.getResourceAsStream(SCHEMA)) {
            if (in == null) {
                throw new IllegalStateException("Не найден файл " + SCHEMA);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать " + SCHEMA, e);
        }
    }
}
