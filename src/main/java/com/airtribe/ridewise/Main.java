package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static RiderService riderService;
    private static DriverService driverService;
    private static RideService rideService;
    private static Scanner scanner;

    public static void main(String[] args) {
        initializeService();
        scanner = new Scanner(System.in);
        System.out.println("==== Welcome to RideWise ======");
        while(true){
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            try{
                switch(choice){
                    case 1 -> addRider();
                    case 2 -> addDriver();
                    case 3 -> viewAvailableDrivers();
                    case 4 -> requestRide();
                    case 5 -> completeRide();
                    case 6 -> viewRides();
                    case 7 -> {
                        System.out.println("Thank you for using RideWise!");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }

            } catch(NoDriverAvailableException e){
                System.out.println("Error: "+ e.getMessage());
            } catch(IllegalArgumentException | IllegalStateException e){
                System.out.println("Error: "+ e.getMessage());
            } catch(Exception e){
                System.out.println("Error: "+ e.getMessage());
            }
            System.out.println();
        }
    }
    private static void initializeService(){
        riderService = new RiderService();
        driverService = new DriverService();

        //OCP: Easily switch strategies without modifying core logic
        RideMatchingStrategy matchingStrategy = new NearestDriverStrategy();
        //RideMatching Stratyegy matchingStrategy = new LeastActiveDriverStrategy();

        FareStrategy fareStrategy = new DefaultFareStrategy();
        //FareStrategy fareStrategy = new PeakHourFareStrategy();

        rideService = new RideService(riderService, driverService, matchingStrategy, fareStrategy);

        //add some sameple data
        riderService.registerRider("Alice", "Downtown");
        riderService.registerRider("Bob", "Uptown");
        driverService.registerDriver("Alice", "Downtown");
        driverService.registerDriver("David", "Midtown                                                                                                                                                              ");
        driverService.registerDriver("Eve", "Uptown");
    }

    private static void displayMenu(){
        System.out.println("\n=== Main Menu ====");
        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Rides");
        System.out.println("7. Exit");
    }
    private static void addRider(){
        System.out.println("\n---- Add New Rider ---");
        String name = getStringInput("Enter name: ");
        String location = getStringInput("Enter location: ");

        Rider rider = riderService.registerRider(name, location);
        System.out.println("Rider registered successfully");
        System.out.println(" Rider ID: "+ rider.getId());
    }
    private static void addDriver(){
        System.out.println("\n---- Add New Driver ---");
        String name = getStringInput("Enter name: ");
        String location = getStringInput("Enter location: ");

        Driver driver = driverService.registerDriver(name, location);
        System.out.println("Driver registered successfully");
        System.out.println(" Driver ID: "+ driver.getId());
    }
    private static void viewAvailableDrivers(){
        System.out.println("\n--- Available Drivers ---");
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        if(availableDrivers.isEmpty()){
            System.out.println("No drivers available at the moment.");
        }else{
            availableDrivers.forEach(driver ->
                    System.out.printf(" %s - %s (%s)%n",
                            driver.getId(), driver.getName(), driver.getCurrentLocation()));
        }
    }
    private static void requestRide(){
        System.out.println("\n---- Request Ride ---");
        String riderId = getStringInput("Enter Rider ID: ");
        double distance = getDoubleInput("Enter distance (in km): ");

        Ride ride = rideService.requestRide(riderId, distance);
        System.out.println("Ride requested successfully");
        System.out.println(" Ride ID: "+ ride.getId());
        System.out.println(" Driver: "+ ride.getDriver().getName());
        System.out.println(" Status: "+ ride.getStatus());

    }
    private static void completeRide(){
        System.out.println("\n--- Complete a Ride ---");
        String rideId = getStringInput("Enter Ride ID: ");

        FareReceipt receipt = rideService.completeRide(rideId);
        System.out.println("Ride Completed!");
        System.out.println(" Total Fare: "+ String.format("%.2f", receipt.getAmount()));
    }
    private static void viewRides(){
        System.out.println("\n--- All Rides ---");
        List<Ride> rides = rideService.getAllRides();
        if(rides.isEmpty()){
            System.out.println("No rides found.");
        }else{
            rides.forEach(ride ->{
                System.out.printf(" %s | Rider: %s | Driver: %s | Distance: %.1fkm | Status: %s%n",
                        ride.getId(), ride.getRider().getName(),
                        ride.getDriver() != null ? ride.getDriver().getName(): "Not assigned",
                        ride.getDistance(), ride.getStatus());
            });
        }
    }
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    private static int getIntInput(String prompt){
        while(true){
            try{
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            }catch(NumberFormatException e){
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }
}





























