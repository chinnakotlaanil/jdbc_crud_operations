package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Executestatements3 {

	public static void main(String[] args) {
		try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/students_info";
			 String user="root";
			 String password="root";
			 Connection connection =DriverManager.getConnection(url,user,password);
			 Statement statement=connection.createStatement();
		ResultSet set=statement.executeQuery("SELECT * FROM student");
		
		
		 while(set.next()) {    
			int s_id=set.getInt(1);
			String s_name=set.getString("s_name");
			String s_email=set.getString("s_email");
			String s_password=set.getString("s_password");
			System.out.println(s_id);
		    System.out.println(s_name);
			System.out.println(s_email);
			System.out.println(s_password);
		}
			 System.out.println("statement executed");
			  
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace(); 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }

	}

}
 