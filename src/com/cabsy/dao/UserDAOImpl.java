package com.cabsy.dao;

// Subclass of UserDAO
// Used to Communicate with Database
import com.cabsy.db.*;
import com.cabsy.model.Users;
import java.sql.*;
import java.util.*;

// Inherits the Interface UserDAO
public class UserDAOImpl implements UserDAO {
	
	private Connection conn;
	
	// Constructor -> Connects to Database
	public UserDAOImpl() {
		conn = DatabaseConnection.getConnection();
	}
		
	// Creating User_ID
	public String newID() {
		String previd = preid();
		if (previd == null) {
			return "CU001";
		}
		else {
			int id_number = Integer.parseInt(previd.substring(2));
			id_number += 1;
			return String.format("CU%03d", id_number);
		}		
	}
	
	public String preid(){
		String sql = "SELECT MAX(USER_ID) AS PREVIOUS_ID FROM USERS";
		try(Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql)	){
			 
			if(rs.next()) {
				return rs.getString("PREVIOUS_ID");
			}
			else {
				return "";
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}	
		return null;
	}
	
	// Register for new User
	@Override
	public boolean registeruser(Users user) {
		
		
		String sql = "INSERT INTO USERS (USER_ID, NAME, EMAIL, PHONE, PASSWORD) VALUES (?, ?, ?, ?, ?)";
		
	    /* PreparedStatment -> Pre-built in java.sql package
	                        -> Major Uses when required to fill Placeholder(?)
		                    -> Special Tool to run SQL Queries Safely
		                    -> Prevents SQL injection (Safe from Hackers)
		                    -> Faster for repeated Queries because it is pre-compiled
        */
		try(PreparedStatement ps = conn.prepareStatement(sql)){
			
			/* setString -> Pre-built in method of PreparedStatement
			             -> Fills placeholder with actual values from Users Object
			*/
			ps.setString(1, newID());
			ps.setString(2, user.getName());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getPhone());
			ps.setString(5, user.getPassword());
			
			// Runs the SQL Commands to Modification
			ps.executeUpdate();
			return true;
		}
		catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
		
		
	// Login User
	@Override
	public Users loginUser(String Email, String Password) {
		String sql = "SELECT * FROM USERS WHERE EMAIL = ? AND PASSWORD = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, Email);
			ps.setString(2, Password);
			
			// ResultSet - Pre-built in method of java.sql package
			// Runs the Query to Read and store it in ResultSet rs
			ResultSet rs = ps.executeQuery();
			
			// Checks whether the rs Data is exists or not
			// rs.next() -> Move cursor to First, after checks orderly
			if(rs.next()){
				
				// If exists, Creates new Object to store and return to it
				Users u = new Users();
				
				// Copies the data from the Database columns
				u.setuserid(rs.getInt("UserID"));
				u.setName(rs.getString("Customer"));
				u.setEmail(rs.getString("Email"));
				u.setPhone(rs.getString("Phone"));
				return u;
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		// If nothing exists, Prints null
		return null;
	}
	
	
	// Get All Elements
	@Override
	public List<Users> getAllUsers(){
		
		// Creates the Empty List to hold all the Objects from Users fetch from Database
		// ArrayList is faster for Searching
		List<Users> users = new ArrayList<>();
		String sql = "SELECT * FROM USERS";
		
		try(Statement st = conn.createStatement()) {
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				
				// Creates objects to Store row data
				Users user = new Users();
				
				// Copies the data from the Database columns
				user.setuserid(rs.getInt("UserID"));
				user.setName(rs.getString("Customer"));
				user.setEmail(rs.getString("Email"));
				user.setPhone(rs.getString("Phone"));
				
				// Adds the one by one Objects into the users list
				users.add(user);
			}		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		// users List returned
		return users;
	}
	}

