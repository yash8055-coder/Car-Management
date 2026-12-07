package com.car.management;
public abstract class Vehicle {

    protected int vehicleId;
    protected String vehicleName;
    protected String color;
    protected  double price;


    public Vehicle() {

    }
    public Vehicle(int vehicleId, String vehicleName,
                   String color,double price) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.color = color;
     
        this.price = price;
    }
    public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getVehicleId() {
        return vehicleId;
    }
    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }
    public String getVehicleName() {
        return vehicleName;
    }
    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public abstract void accept();
    public abstract void show();
}