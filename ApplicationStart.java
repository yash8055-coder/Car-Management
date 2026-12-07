package com.car.management;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class ApplicationStart {

	private static List<Car> cars = new ArrayList<Car>();
	static Scanner sc = new Scanner(System.in);
	
	public static void sortAscending() {

	    Collections.sort(cars);
	    System.out.println("Cars Sorted By Ascending Price");
	    showAllCars();
	}
	public static void sortDescending() {

	    Collections.sort(cars, Collections.reverseOrder());

	    System.out.println("Cars Sorted By Descending Price");

	    showAllCars();
	}

    public static void showMenu() {

        int choice;

        do {
            System.out.println("\n===== CAR MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Car");
            System.out.println("2. Search Car");
            System.out.println("3. Delete Car");
            System.out.println("4. Update Car");
            System.out.println("5. Show All Cars");
            System.out.println("6. Exit");
            System.out.println("7. Sort Ascending");
            System.out.println("8. Sort Descending");

            System.out.print("Enter Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addCar();
                    break;

                case 2:
                    searchCar();
                    break;

                case 3:
                    deleteCar();
                    break;

                case 4:
                    updateCar();
                    break;

                case 5:
                    showAllCars();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;
                
                case 7:
                    sortAscending();
                    break;

                case 8:
                    sortDescending();
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }
    public static void addCar() {

        Car car = new Car();
        car.accept();

        for (Car c : cars) {
            if (c.getVehicleId() == car.getVehicleId()) {
                System.out.println("Car ID Already Exists!");
                return;
            }
        }

        cars.add(car);
        System.out.println("Car Added Successfully!");
    }
    public static void searchCar() {

        System.out.print("Enter Car ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Car c : cars) {
            if (c.getVehicleId() == id) {
                c.show();
                return;
            }
        }
        System.out.println("Car Not Found!");
    }
    public static void deleteCar() {

        System.out.print("Enter Car ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getVehicleId() == id) {
                cars.remove(i);
                System.out.println("Car Deleted Successfully!");
                return;
            }
        }

        System.out.println("Car Not Found!");
    }
    public static void updateCar() {

        System.out.print("Enter Car ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < cars.size(); i++) {

            if (cars.get(i).getVehicleId() == id) {

                Car car = new Car();
                car.accept();

                if (car.getVehicleId() != id) {
                    for (Car c : cars) {
                        if (c.getVehicleId() == car.getVehicleId()) {
                            System.out.println("Car ID Already Exists!");
                            return;
                        }
                    }
                }
                cars.set(i, car);
                System.out.println("Car Updated Successfully!");
                return;
            }
        }
        System.out.println("Car Not Found!");
    }
    public static void showAllCars() {
        if (cars.isEmpty()) {
            System.out.println("No Cars Available!");
            return;
        }
        for (Car c : cars) {
            c.show();
        }
    }
}