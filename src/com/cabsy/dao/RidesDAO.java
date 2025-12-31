package com.cabsy.dao;

import java.sql.*;
import java.util.List;
import com.cabsy.model.Rides;
import com.cabsy.model.Drivers;

public interface RidesDAO {
	
	// Creating New Ride_ID for Ride Booking
	String newRideid();
	
	// Find Available Drivers;
    Drivers findDriver();
    
    // Update Driver Status
    boolean updateDriverStatus(String driverId, String status);
    
    // 
    boolean completeRide(String rideId, Time arrival);
	
	// Book a New Ride
    boolean addRide(Rides ride);  
        
    // View All Rides
    List<Rides> getAllRides();
    
    // Find Random Ride by RideID
    Rides findRide(String userId);
}