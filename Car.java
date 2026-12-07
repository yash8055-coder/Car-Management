package com.car.management;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;

public class Car extends Vehicle implements Comparable<Car>{

public static void main(String[] args) {

    ApplicationStart.showMenu();
}
    private Fuel fuel;
	
    static Scanner sc = new Scanner(System.in);
    
    public Car() {
    }
    
    public Car(int vehicleId, String vehicleName, double price,
               String color, Fuel fuel) {

        super(vehicleId, vehicleName, color, price);
        this.fuel = fuel;
    }
    public Fuel getFuel() {
        return fuel;
    }
    public void setFuel(Fuel fuel) {
        this.fuel = fuel;
    }
    @Override
    public void accept() {
        System.out.println("Enter Vehicle ID:");
        vehicleId = Integer.parseInt(sc.nextLine());

        System.out.println("Enter Vehicle Name:");
        vehicleName = sc.nextLine();

  //      System.out.println("Enter Color:");
 //      color = sc.nextLine();

 //      System.out.println("Enter Brand:");
 //       brand = sc.nextLine();
        
        System.out.println("Enter Price:");
        price = Double.parseDouble(sc.nextLine());

        System.out.println("Select Fuel:");
        System.out.println("1. Petrol");
        System.out.println("2. Diesel");
        System.out.println("3. CNG");

        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {

            case 1:
                fuel = new Petrol("Petrol", 105.50);
                break;

            case 2:
                fuel = new Diesel("Diesel", 92.50);
                break;

            case 3:
                fuel = new Cng("CNG", 85.00);
                break;

            default:
                System.out.println("Invalid Fuel Choice!");
        }
    }

    @Override
    public void show() {
        System.out.println(toString());
    }
    @Override
    public String toString() {
        return "\nVehicle ID: " + vehicleId
                + "\nVehicle Name: " + vehicleName
                + "\nColor: " + color
                + "\nFuel: " + fuel
                +"\nprice: "+price;
    }
    @Override
    public int compareTo(Car c) {

        if (this.getPrice() > c.getPrice()) {
            return 1;
        }
        else if (this.getPrice() < c.getPrice()) {
            return -1;
        }
        else {
            return 0;
        }
    }
}