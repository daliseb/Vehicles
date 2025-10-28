package com.pluralsight;

public class Vehicle {
    private String color;
    private int numberOfPassengers;
    private int mileage;

    public Vehicle(String color, int numberOfPassengers, int mileage) {
        this.color = color;
        this.numberOfPassengers = numberOfPassengers;
        this.mileage = mileage;
    }

    public Vehicle() {

    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
}
