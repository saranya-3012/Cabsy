package com.cabsy.dao;
import com.cabsy.model.Drivers;
import java.util.List;

public interface DriverDAO {
	
	// Create new 
	// Register for New Driver
	boolean registerdriver (Drivers driver);
	
	// Change the Car Number
	boolean updatecarno (String DriverID, String NewCarNo);
	
	// Update the Status of Drivers
    boolean updatestatus (String DriverID, String Status);
    
    // Get all Drivers
    List<Drivers> getAllDrivers();
    
    // Get Drivers by their ID
    Drivers getDriver (String DriverID);
}