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
		// 6. Filter students belonging to section GL
		System.out.println("\n=== GL STUDENTS ===");
		String sql = "SELECT * FROM students WHERE section = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
		    // Set the first parameter
		    ps.setString(1, "GL");
		    // Execute query
		    try (ResultSet rs = ps.executeQuery()) {
		        while (rs.next()) {
		        	int id = rs.getInt("id");
            			String name = rs.getString("name");
            			String section = rs.getString("section");
          			double grade = rs.getDouble("grade");
		            	System.out.println(id + " | " + name + " | " + section + " | " + grade);
        		}
    		    }
		}
            }
        } catch (IOException | SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
