package com.cabsy.model;

import java.sql.*;

public class Rides {
    private String rideId;
    private String userId;
    private String driverId;
    private String startLocation;
    private String destination;
    private Time takeTime;
    private Time arrival;   // Optional
    private double earning;      // Calculated
    private Date bookingDate;    // Auto from DB

    // Normal Constructor
    public Rides() {}

    // Parameterized Constructor
    public Rides(String RideId, Date Date, String userId, String driverId, String startLocation, String destination, Time takeTime, Time Departure, long earning) {
        this.rideId = RideId;
        this.bookingDate = Date;
    	this.userId = userId;
        this.driverId = driverId;
        this.startLocation = startLocation;
        this.destination = destination;
        this.takeTime = takeTime;
        this.arrival = Departure;
        this.earning = earning;
    }

    // Getters & Setters
    public String getRideId() { return rideId; }
    public void setRideId(String rideId) { this.rideId = rideId; }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }
    
    public String getStartLocation() { return startLocation; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }
    
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    
    public Time getTakeTime() { return takeTime; }
    public void setTakeTime(Time takeTime) { this.takeTime = takeTime; }
    
    public Time getArrival() { return arrival; }
    public void setArrival(Time arrival) { this.arrival = arrival; }
    
    public double getEarning() { return earning; }
    public void setEarning(double earning) { this.earning = earning; }
    
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
}