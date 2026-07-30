package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class db2 {

    private static final String URL = "jdbc:mysql://localhost:3306/db2";
    private static final String USER = "root";
    private static final String PASSWORD = "pravalika!@12";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try {
            Connection con = getConnection();
            System.out.println("Connected Successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}