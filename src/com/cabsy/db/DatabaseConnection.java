package com.cabsy.db;

// Required package to connect with SQL
import java.sql.*;
public class DatabaseConnection {
	
	// Connection is a Interface & object of java.sql.*
	private static Connection connection;

	// Here Connection is a return type of the method
	public static Connection getConnection() {
		
		// Always checks whether the connection is exists or not
		if (connection == null) {
			
			// Always use try/catch to avoid Exception errors
			try {
				
				// Calls the Driver which has know to communicate with SQL (Used to interaction)
				// Class is a Built-in class in Java 
				// forName is a built-in Method of Class
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				// Gives our url, Username, Password to connect
				String url = "jdbc:mysql://localhost:3306/cabsy_db";
				String Username = "root";
				String Password = "root";
				
				// DriverManager is like a Restaurant Manager
				// This knows all variables, methods and objects which is best to use this 
				connection = DriverManager.getConnection(url, Username, Password);
				System.out.println("SQL Connect with Java using JDBC successfully!");
			}
			
			catch (ClassNotFoundException e){
				e.printStackTrace();
			}
			catch (SQLException e){
				e.printStackTrace();
			}
		}
		return connection;
		
	}
	
	// If we do not declare main method the output doesn't prints
	public static void main(String args[]) {
		DatabaseConnection.getConnection();
	}
}
