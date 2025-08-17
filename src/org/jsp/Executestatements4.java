package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Executestatements4 {

	public static void main(String[] args) {
		try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/students_info";
			 String user="root";
			 String password="root";
			 Connection connection =DriverManager.getConnection(url,user,password);
			 Statement statement=connection.createStatement();
		int	value= statement.executeUpdate("INSERT INTO student VALUES(6,'chinna','ch@123.com','45%')");
		System.out.println(value);
			 statement.executeUpdate("UPDATE student SET s_name='may' where s_id=6");
			 statement.executeUpdate("DELETE from student where s_id=6");
			 statement.executeUpdate("SELECT * FROM student");//SQLEXCEPTION
			 System.out.println("statement executed");
			  
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace(); 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }

	}

}
