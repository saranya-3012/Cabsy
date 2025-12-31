package com.cabsy.main;

import java.time.*;
import java.sql.*;
import com.cabsy.db.*;
import com.cabsy.dao.*;
import com.cabsy.model.*;
import java.util.*;

public class Ridetest {

    public static void main(String[] args) throws Exception {
    	Rides ride = new Rides();
    	RidesDAO Rides = new RidesDAOImpl();
    	Scanner scan = new Scanner(System.in);

    	System.out.println("1. Book a Ride");
    	System.out.println("2. View All Rides");
    	System.out.println("3. View One Ride Information");
    	System.out.println("Enter you Choice : ");
    	int choice = scan.nextInt();
    	scan.nextLine();
    	
    	switch(choice) {
    	
    // Book a New Ride
    	case 1 :
    		RidesDAOImpl ob = new RidesDAOImpl();
    		
    		String RideId = ob.newRideid();
    		LocalDate Rdate = LocalDate.now();
    		System.out.println("User ID : ");
    		String User_Id = scan.nextLine();
    		scan.nextLine();
    		System.out.println("Pickup location : ");
    		String pickup = scan.nextLine();
    		System.out.println("Drop Location : ");
    		String drop = scan.nextLine();
    		System.out.println("Pickup Time : ");
    		String input = scan.nextLine();
    		LocalTime picktime = LocalTime.parse(input);
    		Time pick = Time.valueOf(picktime);
    		
    		long earning = ob.earn(ride);
    		Drivers dri = ob.findDriver();
    		String drname = dri.getDriverID();
    		long amount = ob.earn(ride);
    		
    		Rides r = new Rides(RideId, Rdate, User_Id, drname, pickup, drop, pick, arrival, amount);
    		boolean registered = ob.addRide(r);
    		System.out.println(registered ? "Registered Successfully!" : "Registration Failed!");
    		break;
    	
    		
    // View All Rides	
    	case 2:
    		List<Rides> li = Rides.getAllRides();
    		for (Rides R : li) {
    			System.out.println(R.getRideId() + "|" + R.getBookingDate() + "|" + R.getUserId() + "|" + R.getDriverId() + "|" +
    		             R.getStartLocation() + "|" + R.getDestination() + "|" +  R.getTakeTime() + "|" + R.getArrival() + "|" + R.getEarning());
    		}
    		break;
    		
    	
    // View Your Own Rides
    	case 3:
    		System.out.println("Your ID : ");
    		String ID = scan.nextLine();
    		RidesDAO dao = new RidesDAOImpl();
    		Rides own = dao.findRide(ID);
    		
    		if(ID != null) {
        		System.out.println("Ride ID : " + own.getRideId());
        		System.out.println("Date : " + own.getBookingDate());
        		System.out.println("Driver ID : " + own.getDriverId());
        		System.out.println("Pickup Location : " + own.getStartLocation());
        		System.out.println("Drop Location : " + own.getDestination());
        		System.out.println("Pickup Time : " + own.getTakeTime());
        		System.out.println("Drop Time : " + own.getArrival());
        		System.out.println("Earning : " + own.getEarning());
    		}
    		else {
    			System.out.println("Invalid User ID");
    		}
    		
    		break;
    	}
    	   	        
        }
}