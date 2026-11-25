import java.io.*;
import java.util.Properties;
import java.sql.*;
public class TestJDBC {
    public static void main(String[] args) {
        Properties config = new Properties();
        try (FileInputStream fis = new FileInputStream(".env")) {

            // 1. Load database configuration
            config.load(fis);
            String url = config.getProperty("DB_URL");
            String user = config.getProperty("DB_USER");
            String password = config.getProperty("DB_PASSWORD", "");

            // 2. Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 3. Establish connection
            try (Connection con = DriverManager.getConnection(url, user, password)) {
                System.out.println("Connected successfully!\n");

                // 4. Create Statement
                try (Statement st = con.createStatement();
                     ResultSet rs = st.executeQuery("SELECT * FROM students")) {

                    // 5. Display students
                    System.out.println("=== ALL STUDENTS ===");
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        String section = rs.getString("section");
                        double grade = rs.getDouble("grade");
                        System.out.println(id + " | " + name + " | " + section + " | " + grade);
                    }
                }
                // 6. Filter students belonging to section GL with PreparedStatement
                String sql = "SELECT * FROM students WHERE section = ?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    // Set the first parameter
                    ps.setString(1, "GL");
                    // Execute query
                    try (ResultSet rs = ps.executeQuery()) {
                        System.out.println("\n=== GL STUDENTS ===");
                        while (rs.next()) {
                            int id = rs.getInt("id");
                                String name = rs.getString("name");
                                String section = rs.getString("section");
                            double grade = rs.getDouble("grade");
                                System.out.println(id + " | " + name + " | " + section + " | " + grade);
                        }
                    }
                }
                // 7. INSERT a new student
                String insertSQL ="INSERT INTO students(name, section, grade) VALUES (?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                    ps.setString(1, "Montassar");
                    ps.setString(2, "GL");
                    ps.setDouble(3, 18.5);
                    int rows = ps.executeUpdate();
                    System.out.println("\n=== INSERT STUDENT ===");
                    System.out.println("Inserted rows: " + rows);
                }
                // 8. UPDATE a student's grade
                String updateSQL = "UPDATE students SET grade = ? WHERE id = ?";
                try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
                    ps.setDouble(1, 19.0);
                    ps.setInt(2, 1);
                    int rows = ps.executeUpdate();
                    System.out.println("\n=== UPDATE STUDENT ===");
                    System.out.println("Updated rows: " + rows);
                }
                // 9. DELETE a student
                String deleteSQL = "DELETE FROM students WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(deleteSQL)) {
                    ps.setInt(1, 3);
                    int rows = ps.executeUpdate();
                    System.out.println("\n=== DELETE STUDENT ===");
                    System.out.println("Deleted rows: " + rows);
                }
                // 10. VERIFY FINAL TABLE
                try (
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM students")
                ) {
                    System.out.println("\n=== FINAL STUDENTS TABLE ===");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("section") + " | " + rs.getDouble("grade"));
                    }
                }
            }
        } catch (IOException | SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
