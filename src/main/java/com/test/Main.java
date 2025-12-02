package com.test;

import com.test.repositories.*;
import com.test.services.VehicleService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Repository repository = null;

        while (repository == null) {
            System.out.print("Choose data source (1) In-Memory (2) MySQL: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> repository = new InMemoryVehicleRepository();
                case "2" -> {
                    try {
                        repository = new MySQLVehicleRepository();
                    } catch (Exception e) {
                        System.out.println("Failed to connect to MySQL: " + e.getMessage());
                        System.out.println("Please check your database and try again.");
                    }
                }
                default -> System.out.println("Invalid choice! Please enter 1 or 2.");
            }
        }

        VehicleService service = new VehicleService(repository);
        App app = new App(service);
        app.run();

        // Close repository if it has a close method
        if (repository instanceof MySQLVehicleRepository mysqlRepo) {
            mysqlRepo.close();
        }

        System.out.println("Application exited.");
    }
}
