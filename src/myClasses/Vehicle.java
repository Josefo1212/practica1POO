package myClasses;

public abstract class Vehicle {
    private String brand;
    private String model;
    private String color;
    private int year;
    private double maximumSpeed;


    public Vehicle(String brand, String model, String color, int year, double maximumSpeed) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.setYear(year);
        this.setMaximumSpeed( maximumSpeed);
    }

    public abstract void description();
    public abstract void openDoors();

    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public String getColor() {
        return color;
    }
    public int getYear() {
        return year;
    }
    public double getMaximumSpeed() {
        return maximumSpeed;
    }
    public void setMaximumSpeed(double maximumSpeed) {
        if(maximumSpeed > 0){
            this.maximumSpeed = maximumSpeed;
        }else{
            System.out.println("La velocidad no puede ser negativa");
        }
    }
    public void setYear(int year) {
        if(year > 0){
            this.year = year;
        }else{
            System.out.println("La velocidad no puede ser negativa");
        }
    }
}
