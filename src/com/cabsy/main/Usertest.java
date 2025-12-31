package com.cabsy.main;

// Handles the Database Operations
import com.cabsy.dao.UserDAO;
import com.cabsy.dao.UserDAOImpl;

import com.cabsy.model.Users;              // All information about Users
import java.util.List;                     // Store multiple Users Object to View all the data
import java.util.Scanner;

public class Usertest {
    public static void main(String[] args) {
    	
    	// Creates the Object of UserDAOImpl
        UserDAO userDAO = new UserDAOImpl();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Cabsy User Menu ===");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. View All Users");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter email: ");
                String email = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();
                System.out.print("Enter phone: ");
                String phone = sc.nextLine();

                Users newUser = new Users(name, email, phone, password);

                // Call registeruser() inside the userDAO for store the data into the database
                boolean registered = userDAO.registeruser(newUser);
                System.out.println(registered ? "Registered successfully!" : "Registration failed!");
                break;

            case 2:
                System.out.print("Enter email: ");
                String e = sc.nextLine();
                System.out.print("Enter password: ");
                String p = sc.nextLine();
                Users user = userDAO.loginUser(e, p);
                
                // If data exists
                if (user != null)
                    System.out.println("✅ Login success! Welcome " + user.getName());
                else
                    System.out.println("Invalid email or password!");
                break;

            case 3:
                List<Users> users = userDAO.getAllUsers();
                for (Users u : users) {
                    System.out.println(u.getuserid() + " | " + u.getName() + " | " + u.getEmail() + " | " + u.getPhone());
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}