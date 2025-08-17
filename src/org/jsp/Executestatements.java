package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Executestatements {

	public static void main(String[] args) {
		try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/students_info";
			 String user="root";
			 String password="root";
			 Connection connection =DriverManager.getConnection(url,user,password);
			 Statement statement=connection.createStatement();
			 statement.execute("INSERT INTO student VALUES(5,'chinna','ch@123.com','45%')");
//			 statement.execute("UPDATE student SET s_name='may' where s_id=2");
//			 statement.execute("DELETE from student where s_id=4");
			 System.out.println("statement executed");
			  
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace();
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }

	}

}
