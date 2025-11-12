package com.avniet.tns.democlass;

public class Car {
    int speed;
    String model;

    void start() {
        System.out.println("Speed of Car: " + speed + " Kmph");
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.speed = 190;
        c.model = "Petrol";
        c.start();
    }
}