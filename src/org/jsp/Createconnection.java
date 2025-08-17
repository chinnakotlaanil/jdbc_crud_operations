package org.jsp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Createconnection {

	public static void main(String[] args) {
	try {
		//step 1 load and Register Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//step 2 create connection
		String url=("jdbc:mysql://localhost:3306/students_info?user=root&password=root");
		Connection connection= DriverManager.getConnection(url);
		System.out.println("connection sucessful");
	}catch(ClassNotFoundException e) {
		e.printStackTrace();
	}catch(SQLException e) {
		e.printStackTrace();
	}
	}

}
