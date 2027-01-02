package com.parcelpoint;

import com.parcelpoint.service.ParcelService;
import com.parcelpoint.model.Parcel;
import com.parcelpoint.util.TablePrinter;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ParcelService parcelService = new ParcelService();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========== PARCELPOINT ==========");
            System.out.println("1. View All Parcels");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                if (!scanner.hasNextLine()) {
                    System.out.println("\nInput closed. Exiting ParcelPoint.");
                    break;
                }

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        viewAllParcels();
                        break;
                    case 0:
                        System.out.println("Thank you for using ParcelPoint!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = -1;
            }

        } while (choice != 0);

        scanner.close();

        com.mysql.cj.jdbc.AbandonedConnectionCleanupThread.checkedShutdown();
    }

    private static void viewAllParcels() {

        try {
            List<Parcel> parcels = parcelService.getAllParcels();
            TablePrinter.printParcels(parcels);

        } catch (SQLException e) {
            System.out.println("Unable to retrieve parcels.");
            System.out.println(e.getMessage());
        }
    }
}