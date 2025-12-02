package com.test;

import com.test.entities.*;
import com.test.services.VehicleService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {
    private final VehicleService service;
    private final Scanner scanner = new Scanner(System.in);

    public App(VehicleService service) {
        this.service = service;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addVehicle();
                case "2" -> listVehicles();
                case "3" -> updateVehicle();
                case "4" -> deleteVehicle();
                case "99" -> running = false;
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println("\n--- Vehicle Inventory ---");
        System.out.println("1. Add Vehicle");
        System.out.println("2. List All Vehicles");
        System.out.println("3. Update Vehicle");
        System.out.println("4. Delete Vehicle");
        System.out.println("99. Quit");
        System.out.print("Choose an option: ");
    }

    private void addVehicle() {
        String type;
        while (true) {
            System.out.print("Do you want to add (1) Car or (2) Motorcycle? ");
            type = scanner.nextLine().trim();
            if ("1".equals(type) || "2".equals(type)) break;
            System.out.println("\nInvalid choice. Enter 1 or 2.");
        }

        System.out.print("Make: ");
        String make = scanner.nextLine().trim();
        System.out.print("Model: ");
        String model = scanner.nextLine().trim();
        int year = readInt("Year: ");

        if ("1".equals(type)) {
            int doors = readInt("Number of Doors: ");
            service.createCar(make, model, year, doors);
        } else {
            boolean sidecar = readBoolean("Has Sidecar (true/false): ");
            service.createMotorcycle(make, model, year, sidecar);
        }

        System.out.println("\nVehicle added successfully!");
    }

    private void listVehicles() {
        List<VehicleEntity> vehicles = service.getAllVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("\nNo vehicles found.");
        } else {
            System.out.println("\n--- Vehicles List ---");
            for (VehicleEntity v : vehicles) {
                if (v instanceof CarEntity car) {
                    System.out.printf("Car -> ID: %d | Make: %s | Model: %s | Year: %d | Doors: %d%n",
                            car.getId(), car.getMake(), car.getModel(), car.getYear(), car.getNumDoors());
                } else if (v instanceof MotorcycleEntity moto) {
                    System.out.printf("Motorcycle -> ID: %d | Make: %s | Model: %s | Year: %d | Sidecar: %b%n",
                            moto.getId(), moto.getMake(), moto.getModel(), moto.getYear(), moto.isHasSidecar());
                }
            }
        }
    }

    private void updateVehicle() {
        long id = readLong("Enter Vehicle ID to update: ");
        Optional<VehicleEntity> optional = service.getVehicleById(id);
        if (optional.isEmpty()) {
            System.out.println("\nVehicle not found!");
            return;
        }

        VehicleEntity v = optional.get();
        System.out.printf("New Make (current: %s): ", v.getMake());
        String input = scanner.nextLine().trim();
        if (!input.isEmpty()) v.setMake(input);

        System.out.printf("New Model (current: %s): ", v.getModel());
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) v.setModel(input);

        System.out.printf("New Year (current: %d): ", v.getYear());
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) {
            try {
                v.setYear(Integer.parseInt(input));
            } catch (NumberFormatException e) {
                System.out.println("Invalid year. Keeping old value.");
            }
        }

        if (v instanceof CarEntity car) {
            System.out.printf("New Number of Doors (current: %d): ", car.getNumDoors());
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                try {
                    car.setNumDoors(Integer.parseInt(input));
                } catch (NumberFormatException e) {
                    System.out.println("\nInvalid number. Keeping old value.");
                }
            }
        }

        if (v instanceof MotorcycleEntity moto) {
            System.out.printf("Has Sidecar (current: %b) true/false: ", moto.isHasSidecar());
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                moto.setHasSidecar(Boolean.parseBoolean(input));
            }
        }

        service.updateVehicle(v);
        System.out.println("\n   Vehicle updated successfully!");
    }

    private void deleteVehicle() {
        long id = readLong("Enter Vehicle ID to delete: ");
        if (service.deleteVehicle(id)) {
            System.out.println("Deleted successfully.");
        } else {
            System.out.println("Vehicle not found.");
        }
    }

    // Utility methods to safely read input
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID. Try again.");
            }
        }
    }

    private boolean readBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true")) return true;
            if (input.equals("false")) return false;
            System.out.println("Enter 'true' or 'false'.");
        }
    }
}
