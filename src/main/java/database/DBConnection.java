
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/medicine_reminder";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            return con;

        } catch (SQLException e) {
            System.err.println("Database Connection Failed!");
            System.err.println("Error: " + e.getMessage());
            return null;
        }
    }
}
