package com.wipro.fbs.util;

public class FlightFullException extends Exception {

    @Override
    public String toString() {
        return "Flight is full! No seats available.";
    }
}
