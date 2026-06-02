package com.wipro.fbs.main;

import java.util.ArrayList;

import com.wipro.fbs.entity.*;
import com.wipro.fbs.service.BookingService;
import com.wipro.fbs.util.*;

public class flightBookingMain {

    public static void main(String[] args) {

        ArrayList<Passenger> passengers = new ArrayList<>();

        passengers.add(new Passenger("P001", "Rahul Sharma", "9876543210"));
        passengers.add(new Passenger("P002", "Neha Gupta", "9123456780"));

        ArrayList<Flight> flights = new ArrayList<>();

        flights.add(new Flight("AI101", "Delhi", "Mumbai", 100, 100, 4500.0));
        flights.add(new Flight("AI202", "Chennai", "Bangalore", 60, 60, 2500.0));

        ArrayList<Booking> bookings = new ArrayList<>();

        BookingService service =
                new BookingService(passengers, flights, bookings);

        // 1. Normal Booking
        try {
            System.out.println("=== NORMAL BOOKING ===");

            Booking b1 =
                    service.bookFlight("P001",
                            "AI101",
                            "2025-02-14");

            System.out.println("Booking Successful!");
            System.out.println("Booking ID : " + b1.getBookingId());

            service.printPassengerBookings("P001");

        } catch (Exception e) {
            System.out.println(e);
        }

        // 2. Invalid Passenger
        try {
            System.out.println("\n=== INVALID PASSENGER TEST ===");

            service.bookFlight("P999",
                    "AI101",
                    "2025-02-14");

        } catch (Exception e) {
            System.out.println(e);
        }

        // 3. Invalid Flight
        try {
            System.out.println("\n=== INVALID FLIGHT TEST ===");

            service.bookFlight("P001",
                    "AI999",
                    "2025-02-14");

        } catch (Exception e) {
            System.out.println(e);
        }

        // 4. Invalid Cancellation
        try {
            System.out.println("\n=== INVALID CANCELLATION TEST ===");

            service.cancelBooking("B999");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}