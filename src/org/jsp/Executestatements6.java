package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.xdevapi.PreparableStatement;
public class Executestatements6 {

	public static void main(String[] args) {
		Connection connection=null;
		PreparedStatement preparedstatement=null;
		try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 String  url="jdbc:mysql://localhost:3306/students_info";
			 String user="root";
			 String password="root";
			 connection =DriverManager.getConnection(url,user,password);
//			PreparedStatement preparestatement=connection.prepareStatement("INSERT INTO student VALUES(?,?,?,?)");
			PreparedStatement preparedStatement=connection.prepareStatement("UPDATE student SET s_id=?,s_name=?,s_email=?,s_password=? where s_id=101");
//			PreparedStatement preparestatement=connection.prepareStatement("DELETE from student where s_id=5");

//			 preparestatement.setInt(1,101);
//			 preparestatement.setString(2,"kumar");
//			 preparestatement.setString(3,"anil@gmail");
//			 preparestatement.setString(4,"anil123");
//			System.out.println( preparestatement.executeUpdate());
			 System.out.println("statement executed");
			  
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace(); 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		finally {
			try {
				if(connection!=null) {
					connection.close();
				}
				if(preparedstatement!=null) {
					preparedstatement.close();
				  }
			}catch(SQLException e) {
			e.printStackTrace();
			}
		}

	}

}
