package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Loadandregister2 {
	public static void main(String[] args) {
		try {
			// Load MySQL Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// Connection Setup
			String url = "jdbc:mysql://localhost:3306/students_info";
			String user = "root";
			String password = "root";
			Connection conn = DriverManager.getConnection(url, user, password);
			
			Scanner sc = new Scanner(System.in);
			boolean running = true;
			while (running) {
				System.out.println("\n--- MENU ---");
				System.out.println("1: Add Student");
				System.out.println("2: Update Student ID");
				System.out.println("3: Remove Student");
				System.out.println("4: Display All Students");
				System.out.println("5: Exit");
				System.out.print("Enter choice: ");
				int choice = sc.nextInt();
				
				switch (choice) {
				case 1:
					System.out.print("Enter ID: ");
					int id = sc.nextInt();
					sc.nextLine(); // consume newline
					System.out.print("Enter Name: ");
					String name = sc.nextLine();
					System.out.print("Enter Email: ");
					String email = sc.nextLine();
					System.out.print("Enter Password: ");
					String pass = sc.nextLine();
					
					String insertSql = "INSERT INTO student (s_id, s_name, s_email, s_password) VALUES (?, ?, ?, ?)";
					PreparedStatement insertPs = conn.prepareStatement(insertSql);
					insertPs.setInt(1, id);
					insertPs.setString(2, name);
					insertPs.setString(3, email);
					insertPs.setString(4, pass);
					int inserted = insertPs.executeUpdate();
					System.out.println("Rows Inserted: " + inserted);
					break;
					
				case 2:
					System.out.print("Enter Current ID: ");
					int currentId = sc.nextInt();
					System.out.print("Enter New ID: ");
					int newId = sc.nextInt();
					String updateSql = "UPDATE student SET s_id=? WHERE s_id=?";
					PreparedStatement updatePs = conn.prepareStatement(updateSql);
					updatePs.setInt(1, newId);
					updatePs.setInt(2, currentId);
					int updated = updatePs.executeUpdate();
					System.out.println("Rows Updated: " + updated);
					break;
					
				case 3:
					System.out.print("Enter ID to Delete: ");
					int deleteId = sc.nextInt();
					
					String deleteSql = "DELETE FROM student WHERE s_id=?";
					PreparedStatement deletePs = conn.prepareStatement(deleteSql);
					deletePs.setInt(1, deleteId);
					int deleted = deletePs.executeUpdate();
					System.out.println("Rows Deleted: " + deleted);
					break;

				case 4:
					String displaySql = "SELECT * FROM student";
					PreparedStatement displayPs = conn.prepareStatement(displaySql);
					ResultSet rs = displayPs.executeQuery();
					
					while (rs.next()) {
						System.out.println(rs.getInt("s_id") + "  " +
		                                               rs.getString("s_name") + "   " +
		                                               rs.getString("s_email") + "   " +
		                                               rs.getString("s_password"));
					}
					break;
				case 5:
					running = false;
					System.out.println("Exiting program...");
					break;

				default:
					System.out.println("Invalid Option!");
					break;
				}
			}
		            
		} catch (ClassNotFoundException e) {
			System.out.println("MySQL Driver not found.");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("SQL Error.");
			e.printStackTrace();
		}
	}
}

    