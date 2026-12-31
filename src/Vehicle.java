// Author: Maidankhan Adilet, group SE-2605
// INHERITANCE: Vehicle is the superclass of Car and Truck.
public class Vehicle {
    private final String brand;
    private final int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public void move() {
        System.out.println(brand + " is moving");
    }

    @Override
    public String toString() {
        return brand + " (" + year + ")";
    }
}
