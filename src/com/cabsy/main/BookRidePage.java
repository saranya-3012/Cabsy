package com.cabsy.main;

import java.util.Scanner;
import com.cabsy.dao.RidesDAOImpl;
import com.cabsy.model.Drivers;

public class BookRidePage {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RidesDAOImpl ridesDAO = new RidesDAOImpl();

        // Step 1: User Inputs
        System.out.print("Enter Pickup Location: ");
        String pickup = sc.nextLine();

        System.out.print("Enter Drop Location: ");
        String drop = sc.nextLine();

        System.out.print("Enter Pickup Time: ");
        String pickupTime = sc.nextLine();

        // Step 2: Show Initial Page
        System.out.println("\n===== RIDER PAGE =====");
        System.out.println("Pickup Location: " + pickup);
        System.out.println("Drop Location: " + drop);
        System.out.println("Pickup Time: " + pickupTime);
        System.out.println("Fare Details: Rs. 250");
        System.out.println("\nStart Driver Searching -> [Ok / Not Ok]");
        String response = sc.nextLine();

        // Step 3: If Ok → Find Driver
        if (response.equalsIgnoreCase("Ok")) {
            System.out.println("\n🔍 Searching for available drivers...");
            Drivers driver = ridesDAO.findDriver();

            if (driver != null) {
                System.out.println("\n🚖 Driver Found!");
                System.out.println("\n===== Ride Details =====");
                System.out.println("Ride ID: " + (int) (Math.random() * 10000));
                System.out.println("Driver Name: " + driver.getDriver_name());
                System.out.println("Vehicle: " + driver.getVehicle());
                System.out.println("Car Number: " + driver.getCar_No());
                System.out.println("Contact: " + driver.getPhone());
                System.out.println("Expected Pickup Time: " + pickupTime);
                System.out.println("\nEnd Ride -> Completed ✅");

                // Update driver status to BOOKED
                ridesDAO.updateDriverStatus(driver.getDriverID(), "BOOKED");
            } else {
                System.out.println("\n❌ No drivers available right now. Please try again later.");
            }
        } else {
            System.out.println("\n🚫 Ride request cancelled.");
        }

        sc.close();
    }
}