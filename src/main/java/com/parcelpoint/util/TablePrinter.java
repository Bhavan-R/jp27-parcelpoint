package com.parcelpoint.util;

import com.parcelpoint.model.Parcel;
import java.util.List;

public class TablePrinter {

    public static void printParcels(List<Parcel> parcels) {

        if (parcels.isEmpty()) {
            System.out.println("No parcels found.");
            return;
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-5s %-12s %-18s %-15s %-18s %-15s %-10s %-10s %-18s %-12s%n",
                "ID", "Tracking No", "Sender", "Phone", "Receiver",
                "City", "Weight", "Charge", "Status", "Booked On");
        System.out.println("----------------------------------------------------------------------------------------------------------------");

        for (Parcel parcel : parcels) {
            System.out.printf("%-5d %-12s %-18s %-15s %-18s %-15s %-10s %-10s %-18s %-12s%n",
                    parcel.getParcelId(),
                    parcel.getTrackingNo(),
                    parcel.getSenderName(),
                    parcel.getSenderPhone(),
                    parcel.getReceiverName(),
                    parcel.getReceiverCity(),
                    parcel.getWeightKg(),
                    parcel.getCharge(),
                    parcel.getStatus(),
                    parcel.getBookedOn());
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------");
    }
}