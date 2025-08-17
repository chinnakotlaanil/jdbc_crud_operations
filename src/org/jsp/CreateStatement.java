package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateStatement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/students_info";
        String user = "root";
        String password = "root";
        try (
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement()
            
        ) {
            System.out.println("Statement created");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}