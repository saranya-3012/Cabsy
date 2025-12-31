package com.cabsy.model;

public class Drivers {

    private String DriverID;
    private String Driver_name;
    private String Phone;
    private String Email;
    private String Password;
    private String Vehicle;
    private String Car_No;
    private String Status;

    public Drivers() {}

    public Drivers(String Driver_name, String Phone, String Email, String Password, String Vehicle, String Car_No, String Status) {
        this.Driver_name = Driver_name;
        this.Phone = Phone;
        this.Email = Email;
        this.Vehicle = Vehicle;
        this.Car_No = Car_No;
        this.Status = Status;
        this.Password = Password;
    }

    public String getDriverID() {
        return DriverID;
    }

    public void setDriverID(String DriverID) {
        this.DriverID = DriverID;
    }

    public String getDriver_name() {
        return Driver_name;
    }

    public void setDriver_name(String Driver_name) {
        this.Driver_name = Driver_name;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String Phone) {
        this.Phone = Phone;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getVehicle() {
        return Vehicle;
    }

    public void setVehicle(String Vehicle) {
        this.Vehicle = Vehicle;
    }

    public String getCar_No() {
        return Car_No;
    }

    public void setCar_No(String Car_No) {
        this.Car_No = Car_No;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }
}