package com.cabsy.dao;

import com.cabsy.db.DatabaseConnection;
import com.cabsy.model.Drivers;
import java.sql.*;
import java.util.*;
import java.lang.*;

public class DriverDAOImpl implements DriverDAO{
	
	private Connection conn;
	
	public DriverDAOImpl() {
		conn = DatabaseConnection.getConnection();
	}

	// Find Previous ID
	public String preid() {
		String sql = "SELECT MAX(DRIVERID) AS PREVIOUS_ID FROM DRIVERS";
		try(Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql)){
			if(rs.next()) {
				return rs.getString("PREVIOUS_ID");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	// Create New Driver ID
		public String newid() {
			String previd = preid();
			if(previd == null){
				return "DR001";
			}
			else{
				int id = Integer.parseInt(previd.substring(2));
				int num = id + 1;
				return String.format("DR%03d", num);
			}
			
		}
		
	// Register for New Driver
	public boolean registerdriver(Drivers driver) {
		
		String sql = "INSERT INTO DRIVERS (DRIVERID, DRIVER_NAME, EMAIL, PHONE, PASSWORD, VEHICLE, CAR_NO, STATUS) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		try(PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, newid());
			ps.setString(2, driver.getDriver_name());
			ps.setString(3, driver.getEmail());
			ps.setString(4, driver.getPhone());
			ps.setString(5, driver.getPassword());
			ps.setString(6, driver.getVehicle());
			ps.setString(7, driver.getCar_No());
			ps.setString(8, driver.getStatus());
			int rows = ps.executeUpdate();
			return rows > 0;
		}
		catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	// Update the Car Number
	public boolean updatecarno (String DriverID, String NewCarNo) {
		String sql = "UPDATE DRIVERS SET CAR_NO = ? WHERE DRIVERID = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, NewCarNo);
			ps.setString(2, DriverID);
			
			// Runs the Query and returns how many rows affected(updated) to rows
			int rows = ps.executeUpdate();
			return rows > 0;		
		}
		catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	// Update the Status of Driver
	public boolean updatestatus (String DriverID, String Status) {
		String sql = "UPDATE DRIVERS SET STATUS = ? WHERE DRIVERID =?";
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, Status);
			ps.setString(2, DriverID);
			
			int rows = ps.executeUpdate();
			return rows > 0;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	// Get All Drivers
	public List<Drivers> getAllDrivers(){
		List<Drivers> drivers = new ArrayList<>();
		String sql = "SELECT * FROM DRIVERS";
		
		try(Statement st = conn.createStatement()){
			ResultSet rs = st.executeQuery(sql);
			
			while(rs.next()) {
				Drivers d = new Drivers();
				
				d.setDriver_name (rs.getString("Driver_Name"));
				d.setEmail (rs.getString("Email"));
				d.setPassword (rs.getString("Password"));
				d.setPhone (rs.getString("Phone"));
				d.setVehicle (rs.getString("Vehicle"));
				d.setCar_No (rs.getString("Car_No"));
				d.setStatus (rs.getString("Status"));			
				drivers.add(d);
			}			
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return drivers;
	}
	
	
	// Find Driver details by their ID
	public Drivers getDriver(String DriverID) {
		String sql = "SELECT * FROM DRIVERS WHERE DRIVERID = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)){
			
			ps.setString(1, DriverID);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				Drivers d = new Drivers();
				
				d.setDriver_name (rs.getString("Driver_Name"));
				d.setEmail (rs.getString("Email"));
				d.setPassword (rs.getString("Password"));
				d.setPhone (rs.getString("Phone"));
				d.setVehicle (rs.getString("Vehicle"));
				d.setCar_No (rs.getString("Car_No"));
				d.setStatus (rs.getString("Status"));			
				return d;
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
