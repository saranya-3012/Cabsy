package com.cabsy.model;

import com.cabsy.db.*;
import java.sql.*;

public class Rider {
	private String Pickup_Loc;
	private String Drop_Loc;
	private String Departure;
	private String Arrival;
	private int Earning;
	private int Ride_ID;
	public String Driver_Name;
	private String Car_No;
	private String Phone;
	
	public Rider() {}
	
	public Rider(String Pickup_Loc, String Drop_Loc, String Departure, String Arrival, int Earning, int Ride_ID, String Driver_Name, String Car_No, String Phone) {
		this.Pickup_Loc = Pickup_Loc;
		this.Drop_Loc = Drop_Loc;
		this.Departure = Departure;
		this.Arrival = Arrival;
		this.Earning = Earning;
		this.Ride_ID = Ride_ID;
		this.Driver_Name = Driver_Name;
		this.Car_No = Car_No;
		this.Phone = Phone;
	}
	
	
	// Getters and Setters
	public String getPickup_Loc() {
		return Pickup_Loc;
	}
	
	public void setPickup_Loc(String Pickup_Loc) {
		this.Pickup_Loc = Pickup_Loc;
	}
	
	public String getDrop_Loc() {
		return Drop_Loc;
	}
	
	public void setDrop_Loc(String Drop_Loc) {
		this.Drop_Loc = Drop_Loc;
	}
	
	public String getDeparture() {
		return Departure;
	}
	
	public void setDeparture(String Departure) {
		this.Departure = Departure;
	}
	
	public String getArrival() {
		return Arrival;
	}
	
	public void setArrival(String Arrival) {
		this.Arrival = Arrival;
	}
	
	public int getRide_ID() {
		return Ride_ID;
	}
	
	public void setRide_ID(int Ride_ID) {
		this.Ride_ID = Ride_ID;
	}
	
	public int getEarning() {
		return Earning;
	}
	
	public void setEarning(int Earning) {
		this.Earning = Earning;
	}
	
	public String getDriver_Name() {
		return Driver_Name;
	}
	
	public void setDriver_Name(String Driver_Name) {
		this.Driver_Name = Driver_Name;
	}
	
	public String getPhone() {
		return Phone;
	}
	
	public void setPhone(String Phone) {
		this.Phone = Phone;
	}
	
	public String getCar_No() {
		return Car_No;
	}
	
	public void setCar_No(String Car_No) {
		this.Car_No = Car_No;
	}

}
