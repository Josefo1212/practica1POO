import myClasses.Car;
import myClasses.Plane;

public  class app {
    public static void main(String[] args) {
        var car1 = new Car("Ford",
                "Mustang",
                "Rojo",
                2020,
                250,
                "V8",
                "Manual");

        var avion1 = new Plane("Boeing",
                "747",
                "Blanco",
                2015,
                900,
                4);
        car1.description();
        car1.startEngine();
        car1.openDoors();
        car1.stopEngine();
        System.out.println("--------------------------------------------------");
        avion1.description();
        avion1.startEngine();
        avion1.openDoors();
        avion1.stopEngine();
    }
}