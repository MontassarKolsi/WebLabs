package dao;

import model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class StudentDAO {

    private static final Properties config = new Properties();

    static {
        String catalinaBase = System.getProperty("catalina.base");

        String envPath = catalinaBase
                + "/webapps/Lab1/.env";

        try (FileInputStream fis = new FileInputStream(envPath)) {
            config.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to load database configuration", e);
        }
    }

    private static final String URL = config.getProperty("DB_URL");
    private static final String USER = config.getProperty("DB_USER");
    private static final String PASSWORD = config.getProperty("DB_PASSWORD");
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try {
            Class.forName(DRIVER);

            try (Connection connection =
                         DriverManager.getConnection(URL, USER, PASSWORD);

                 PreparedStatement statement =
                         connection.prepareStatement(sql);

                 ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Student student = new Student();

                    student.setId(result.getInt("id"));
                    student.setName(result.getString("name"));
                    student.setSection(result.getString("section"));
                    student.setGrade(result.getDouble("grade"));

                    students.add(student);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error retrieving students from database", e);
        }

        return students;
    }
}