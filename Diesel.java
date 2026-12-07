package com.car.management;
public class Diesel implements Fuel {

    private String name;
    private double price;

    public Diesel() {

    }

    public Diesel(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String fuelName() {
        return name;
    }

    public void show() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Fuel: " + name + ", Price: " + price;
    }
}