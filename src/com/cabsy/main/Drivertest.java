package com.cabsy.main;

import java.util.*;
import com.cabsy.dao.*;
import com.cabsy.model.Drivers;

public class Drivertest {

	public static void main(String[] args) {
		DriverDAO Driverob = new DriverDAOImpl();
		Scanner scan = new Scanner(System.in);
		
	 while(true) {
		System.out.println("=== CABSY DRIVER MENU ===");
		System.out.println("1. Register New Driver");
		System.out.println("2. Update the Car Number");
		System.out.println("3. Update the Driver's Status");
		System.out.println("4. View the Drivers List");
		System.out.println("5. Find Driver");
		System.out.println("6. My Rides ");
		System.out.println("Enter your Choice : ");
		int Choice = scan.nextInt();
		scan.nextLine();
		
		switch(Choice) {
		
	// Register New Driver
		case 1:
			System.out.println("Enter Driver Name : ");
			String Name = scan.nextLine();
			System.out.println("Enter Email : ");
			String Email = scan.nextLine();
			System.out.println("Enter Phone No : ");
			String Phone = scan.nextLine();
			System.out.println("Enter Strong Password : ");
			String Password = scan.nextLine();
			System.out.println("Enter Vehicle : ");
			String Vehicle = scan.nextLine();
			System.out.println("Enter Vehicle No : ");
			String VehNo = scan.nextLine();
			System.out.println("Enter your Current Status (Available/ Busy/ Offline) : ");
			String Status = scan.nextLine();
			
			Drivers newdriver = new Drivers(Name, Phone, Email, Password, Vehicle, VehNo, Status);
			boolean registered = Driverob.registerdriver(newdriver);
			System.out.println(registered ? "Registered successfully!" : "Registration failed!");
			break;
		
			
	// Update New Vehicle Number
		case 2:
			System.out.println("Enter DriverID : ");
			String driverid = scan.nextLine();
			scan.nextLine();
			System.out.println("Enter new Vehicle Number : ");
			String num = scan.nextLine();
			
			boolean updated = Driverob.updatecarno(driverid, num);
			System.out.println(updated ? "Vehicle Number Changed!" : " Update Failed!");
			break;
			
			
	// Update the Status of the Driver
		case 3:
			System.out.println("Enter DriverID : ");
			String id = scan.nextLine();
			scan.nextLine();
			System.out.println("Update you Status(Available/ Busy/ Offline) : ");
			String status = scan.nextLine();
			
			boolean done = Driverob.updatestatus(id, status);
			System.out.println(done ? "Status Updated!" : "Update Failed!");
			break;
			
			
	// Get all Drivers
		case 4:
			List<Drivers> list = Driverob.getAllDrivers();
			for (Drivers l : list) {
				System.out.println(l.getDriver_name() + "|" + l.getPhone() + "|" + l.getEmail() + "|" + l.getPassword() + "|" + l.getVehicle() + "|" + l.getCar_No() + "|" + l.getStatus());
			}
			break;
				
				
	// Find Drivers By their Details
		case 5:
			System.out.println("Enter you ID No : ");
			String ID = scan.nextLine();
			Drivers driv = Driverob.getDriver(ID);
			
			if (driv != null) {
				System.out.println("Name : " + driv.getDriver_name());
				System.out.println("Email : " + driv.getEmail());
				System.out.println("Phone : " + driv.getPhone());
				System.out.println("Password : " + driv.getPassword());
				System.out.println("Vehicle : " + driv.getVehicle());
				System.out.println("Vehicle No : " + driv.getCar_No());
				System.out.println("Status : " + driv.getStatus());
			}
			else {
				System.out.println("No Drivers found with this ID ! ");
			}
			break;
			
			default:
				System.out.println("Invalid Choice!");
			}		
		}
	
	
	 }
	}