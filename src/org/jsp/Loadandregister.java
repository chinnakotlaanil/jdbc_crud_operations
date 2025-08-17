package org.jsp;


import java.sql.DriverManager;
import java.sql.SQLException;
import com.mysql.cj.jdbc.Driver;

public class Loadandregister {
  public static void main(String[] args) {
	try {
		Driver driver=new Driver();
	    DriverManager.registerDriver(driver); 
	   System.out.println("load and store done");
	}catch(SQLException e) {
		e.printStackTrace();
	}
}
}
