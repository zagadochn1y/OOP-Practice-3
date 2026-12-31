// Author: Maidankhan Adilet, group SE-2605
public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Inheritance (is-a) ===");
        Vehicle[] vehicles = {
            new Vehicle("Generic vehicle", 2015),
            new Truck("Volvo", 2020, 18000)
        };
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
            vehicle.move(); // the overridden version is called for Truck
        }

        System.out.println("\n=== 2. Composition (part-of) ===");
        Car toyota = new Car("Toyota", 2022, 180); // the engine is created inside Car
        System.out.println(toyota);
        toyota.start();
        toyota.stop();

        System.out.println("\n=== 3. Aggregation (has-a) ===");
        toyota.move(); // no driver yet
        Driver driver = new Driver("Adilet"); // the driver is created outside Car
        toyota.setDriver(driver);
        toyota.start();
        toyota.move();
        toyota.stop();

        toyota.setDriver(null); // the driver leaves the car but still exists
        System.out.println(driver + " still exists without the car");

        Car bmw = new Car("BMW", 2023, 250);
        bmw.setDriver(driver); // the same driver is used by another car
        bmw.start();
        bmw.move();
        bmw.stop();
    }
}
