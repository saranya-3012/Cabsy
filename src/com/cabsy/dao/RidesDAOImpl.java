package com.cabsy.dao;

import java.sql.*;
import java.util.*;
import com.cabsy.db.*;
import com.cabsy.model.Rides;
import com.cabsy.model.Drivers;

public class RidesDAOImpl implements RidesDAO {

	// Database Connection
    private Connection conn;

    public RidesDAOImpl() {
        conn = DatabaseConnection.getConnection();
    }   
    
   // Incrementing Ride_ID
    public String newRideid(){
    	String previd = preid();
    	String id = "";
    	if(previd == null) {
    		return "RS001";
    	}
    	else {
    		for(int i = 2; i < 5; i++) {
        		char letter = previd.charAt(i);
        		id = id + letter;
        	}
        	int change_id = Integer.parseInt(id); 
        	change_id += 1;
        	String CurID = "RS" + change_id;
        	return CurID;
    	}   	
    }
    
    // Finding Previous Ride_ID
    public String preid(){            	
    	String sql = " SELECT MAX(RIDE_ID) AS PREVIOUS_ID FROM RIDES";
    	try(Statement st = conn.createStatement();
    		ResultSet rs = st.executeQuery(sql)) {
    		
    		if (rs.next()) {
    		    return rs.getString("PREVIOUS_ID");
    		}
    	}
    	catch (Exception e) {
    		e.printStackTrace();
    	}
    	return null;
    }

    // Earning Amount 
    public long earn(Rides ob) {
    	if(ob.getArrival() != null && ob.getTakeTime() != null) {
        	long earning = ob.getArrival().getTime() - ob.getTakeTime().getTime();       	
        	long amount = (earning / 60000) * 10;
        	return amount;
    	}
    	return 0;
    }
    
    // Book a New Ride
    @Override
    public boolean addRide(Rides ride) {
        String sql = "INSERT INTO rides (User_ID, DriverID, Pickup_Loc, Drop_Loc, Departure, Earning) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, ride.getUserId());
            pstmt.setString(2, ride.getDriverId());
            pstmt.setString(3, ride.getStartLocation());
            pstmt.setString(4, ride.getDestination());
            pstmt.setTime(5, ride.getTakeTime()); // departure time
            pstmt.setDouble(6, 0.0); // initial earning

            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        ride.setRideId(rs.getString("RideId"));
                        System.out.println("Ride booked successfully! Ride ID: " + ride.getRideId());
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Find Available Driver 
    @Override
    public Drivers findDriver() {
        String sql = "SELECT * FROM drivers WHERE Status = 'Available' LIMIT 1";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                Drivers driver = new Drivers();
                driver.setDriverID(rs.getString("DriverID"));
                driver.setDriver_name(rs.getString("Driver_Name"));
                driver.setPhone(rs.getString("Phone"));
                driver.setEmail(rs.getString("Email"));
                driver.setVehicle(rs.getString("Vehicle"));
                driver.setCar_No(rs.getString("Car_No"));
                driver.setStatus(rs.getString("Status"));
                return driver;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean updateDriverStatus(String driverId, String status) {
        String sql = "UPDATE drivers SET Status = ? WHERE DriverID = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, status);
            pstmt.setString(2, driverId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean completeRide(String rideId, Time arrival) {
        Rides ride = findRide(rideId);
        if (ride == null) return false;

        // 1️⃣ Calculate earning (you can change logic as needed)
        double earning = 200.0;
        ride.setEarning(earning);
        ride.setArrival(arrival);

        String updateRide = "UPDATE rides SET Arrival = ?, Earning = ? WHERE Ride_ID = ?";
        String findDriver = "SELECT DriverID FROM rides WHERE Ride_ID = ?";
        String updateDriver = "UPDATE drivers SET Status = 'Available' WHERE DriverID = ?";

        try {
            // 2️⃣ Update ride info
            PreparedStatement ps1 = conn.prepareStatement(updateRide);
            ps1.setTime(1, arrival);
            ps1.setDouble(2, earning);
            ps1.setString(3, rideId);
            ps1.executeUpdate();

            // 3️⃣ Find the driver for that ride
            PreparedStatement ps2 = conn.prepareStatement(findDriver);
            ps2.setString(1, rideId);
            ResultSet rs = ps2.executeQuery();
            int driverId = 0;
            if (rs.next()) {
                driverId = rs.getInt("DriverID");
            }

            // 4️⃣ Change driver status back to Available
            if (driverId != 0) {
                PreparedStatement ps3 = conn.prepareStatement(updateDriver);
                ps3.setInt(1, driverId);
                ps3.executeUpdate();
                System.out.println("Driver " + driverId + " is now Available again!");
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Rides> getAllRides() {
        List<Rides> ridesList = new ArrayList<>();
        String sql = "SELECT * FROM rides";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Rides ride = new Rides();
                ride.setRideId(rs.getString("Ride_Id"));
                ride.setUserId(rs.getString("User_Id"));
                ride.setDriverId(rs.getString("DriverID"));
                ride.setStartLocation(rs.getString("Pickup_Loc"));
                ride.setDestination(rs.getString("Drop_Loc"));
                ride.setTakeTime(rs.getTime("Departure"));
                ride.setArrival(rs.getTime("Arrival"));
                ride.setEarning(rs.getDouble("Earning"));
                ride.setBookingDate(rs.getDate("Ride_Date"));
                ridesList.add(ride);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ridesList;
    }

    @Override
    public Rides findRide(String userId) {
        String sql = "SELECT * FROM rides WHERE User_ID = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Rides ride = new Rides();
                    ride.setRideId(rs.getString("Ride_ID"));
                    ride.setUserId(rs.getString("User_ID"));
                    ride.setDriverId(rs.getString("DriverID"));
                    ride.setStartLocation(rs.getString("Pickup_Loc"));
                    ride.setDestination(rs.getString("Drop_Loc"));
                    ride.setTakeTime(rs.getTime("Departure"));
                    ride.setArrival(rs.getTime("Arrival"));
                    ride.setEarning(rs.getDouble("Earning"));
                    ride.setBookingDate(rs.getDate("Ride_Date"));
                    return ride;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}