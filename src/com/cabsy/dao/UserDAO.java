package com.cabsy.dao;

import com.cabsy.model.Users;
import java.util.List;

public interface UserDAO {
	
	// Create UserID
	String preid();
	String newID();
	
	// For Register a new User
	boolean registeruser(Users user);
	
	// For Login with Email and Password
	Users loginUser(String Email, String Password);
	
	// Get all Users (For Admin view)
	      // List<Users>   --> List of Users Objects
	      // getAllUsers() --> Describes in UserDAOImpl
	List<Users> getAllUsers();

}
