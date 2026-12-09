package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection myConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/employee";
        String username = "root";
        String password = "root";

        try {
            // Explicitly register the MySQL driver for Tomcat/Servlet environments
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found in WEB-INF/lib!", e);
        }

        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {
        System.out.println("Testing database connection...");

        try (Connection conn = myConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("SUCCESS: Connected to the 'employee' database!");
            }
        } catch (SQLException e) {
            System.out.println("FAILED: Could not connect to the database.");
            e.printStackTrace();
        }
    }
}
