package com.cabsy.dao;

import java.sql.*;
import java.util.*;
import com.cabsy.db.*;
import com.cabsy.model.Rides;
import com.cabsy.model.Drivers;

public class RidesDAOImpl2 implements RidesDAO {
	
	public static void main(String args[]) {

	// Database Connection
    private Connection conn;

    public RidesDAOImpl2() {
        conn = DatabaseConnection.getConnection();
    }

    // Book a New Ride
    @Override
    public boolean addRide(Rides ride) {
        String sql = "INSERT INTO rides (UserID, DriverID, Pickup_Loc, Drop_Loc, Departure, Earning) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, ride.getUserId());
            pstmt.setInt(2, ride.getDriverId());
            pstmt.setString(3, ride.getStartLocation());
            pstmt.setString(4, ride.getDestination());
            pstmt.setTimestamp(5, ride.getTakeTime()); // departure time
            pstmt.setDouble(6, 0.0); // initial earning

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        ride.setRideId(rs.getInt(1));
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

	}
}
