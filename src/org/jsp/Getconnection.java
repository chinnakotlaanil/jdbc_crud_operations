package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Getconnection {

	public static void main(String[] args) {
		try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/students_info";
			 String user="root";
			 String password="root";
			 Connection connection =DriverManager.getConnection(url,user,password);
			 Statement statement=connection.createStatement();
			 System.out.println("statement created");
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace();
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		
	}

}
