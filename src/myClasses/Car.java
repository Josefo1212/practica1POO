package myClasses;

import myInterfaces.Engine;

public class Car extends Vehicle implements Engine {
    private String engineType;
    private String transmision;

    public Car(String brand, String model, String color, int year, double maximumSpeed, String engineType, String transmision) {
        super(brand, model,color, year, maximumSpeed);
        this.engineType = engineType;
        this.transmision = transmision;
    }
    public void description(){
        System.out.println("Coche: " + getBrand() + " " + getModel() + " de color " + getColor() + " del año " + getYear() + " con una velocidad maxima de " + getMaximumSpeed() + "km/h con un motor " + engineType + " y transmision " + transmision);
    }
    public void startEngine() {
        System.out.println("El motor del coche " + getBrand() + " " + getModel() + " ha sido encendido.");
    }
    public void stopEngine() {
        System.out.println("El motor del coche " + getBrand() + " " + getModel() + " ha sido apagado.");
    }
    public void openDoors() {
        System.out.println("El maletero del coche " + getBrand() + " " + getModel() + " se abrio.");
    }


}
