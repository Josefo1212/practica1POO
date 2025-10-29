package myClasses;

import myInterfaces.Engine;

public class Plane extends Vehicle implements Engine {
    private int numberOfEngines;


    public Plane(String brand, String model, String color, int year, double maximumSpeed, int numberOfEngines) {
        super(brand, model, color, year, maximumSpeed);
        this.numberOfEngines = numberOfEngines;
    }
    public void description() {
        System.out.println("Avion: " + getBrand() + " " + getModel() + " de color " + getColor() + " del año " + getYear() + " con una velocidad de maxima " + getMaximumSpeed() + "km/h con " + numberOfEngines + " motores.");
    }
    public void startEngine() {
        System.out.println("Las turbinas del avion " + getBrand() + " " + getModel() + " han sido encendidas.");
    }
    public void stopEngine() {
        System.out.println("Las turbinas del avion " + getBrand() + " " + getModel() + " han sido apagadas.");
    }
    public void openDoors() {
        System.out.println("Se abrion las puertas de emergencia del avion " + getBrand() + " " + getModel() + ".");
    }
}
