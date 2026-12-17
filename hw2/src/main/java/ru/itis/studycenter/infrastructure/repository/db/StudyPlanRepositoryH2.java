package ru.itis.studycenter.infrastructure.repository.db;

import ru.itis.studycenter.domain.model.StudyPlanEntry;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryH2 implements StudyPlanRepository {
    //language=SQL
    private static final String SQL_INSERT =
            "insert into study_plan(student_email, course_id, created_at) values (?, ?, ?)";
    //language=SQL
    private static final String SQL_SELECT_BY_EMAIL =
            "select student_email, course_id, created_at from study_plan " +
            "where lower(student_email) = lower(?) order by created_at";
    //language=SQL
    private static final String SQL_EXISTS =
            "select 1 from study_plan where lower(student_email) = lower(?) and course_id = ?";

    private final Connection connection;

    public StudyPlanRepositoryH2(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(StudyPlanEntry entry) {
        try (PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            statement.setString(1, entry.getStudentEmail());
            statement.setInt(2, entry.getCourseId());
            statement.setTimestamp(3, Timestamp.valueOf(entry.getCreatedAt()));
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Не удалось сохранить запись плана: " + e.getMessage(), e);
        }
    }

    @Override
    public List<StudyPlanEntry> findByStudentEmail(String studentEmail) {
        try (PreparedStatement statement = connection.prepareStatement(SQL_SELECT_BY_EMAIL)) {
            statement.setString(1, studentEmail);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<StudyPlanEntry> result = new ArrayList<>();
                while (resultSet.next()) {
                    result.add(new StudyPlanEntry(
                            resultSet.getString("student_email"),
                            resultSet.getInt("course_id"),
                            resultSet.getTimestamp("created_at").toLocalDateTime()));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Не удалось получить план обучения: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean exists(String studentEmail, Integer courseId) {
        try (PreparedStatement statement = connection.prepareStatement(SQL_EXISTS)) {
            statement.setString(1, studentEmail);
            statement.setInt(2, courseId);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Не удалось проверить план обучения: " + e.getMessage(), e);
        }
    }
}
