package org.jsp;
import java.sql.Statement;
import java.util.Arrays;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.xdevapi.PreparableStatement;
public class Executestatements5 {
	
	public static void main(String[] args) {
		Connection connection=null;
		Statement statement=null;
		try{
			 Class.forName("com.mysql.cj.jdbc.Driver");
 connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/students_info?user=root&password=root");
			 statement =connection.createStatement();
statement.addBatch("INSERT INTO student VALUES(401,'anil','anil@gmail','an123')");
statement.addBatch("INSERT INTO student VALUES(402,'kumar','anil@gmail','an123')");
statement.addBatch("INSERT INTO student VALUES(403,'mahi','anil@gmail','an123')");
statement.addBatch("INSERT INTO student VALUES(404,'naana','anil@gmail' ,'an123')");
statement.addBatch("UPDATE student SET s_name='aaaaa' WHERE s_name='sara'");
int[] arr=statement.executeBatch();
System.out.println(Arrays.toString(arr));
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
				if(statement!=null) {
					statement.close();
				  }
			}catch(SQLException e) {
			e.printStackTrace();
			}
		}

	}

}
