import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb"; // DB name = testdb
        String username = "root";
        String password = "your_password";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Connected to database!");

            // INSERT query
            String insertQuery = "INSERT INTO students (name, age, course) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(insertQuery);
            pstmt.setString(1, "Aariz");
            pstmt.setInt(2, 20);
            pstmt.setString(3, "AI Engineering");
            pstmt.executeUpdate();
            System.out.println("✅ Record inserted!");

            // SELECT query
            String selectQuery = "SELECT * FROM students";
            pstmt = conn.prepareStatement(selectQuery);
            rs = pstmt.executeQuery();

            System.out.println("\nStudent Records:");
            System.out.println("-------------------------");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("course")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
