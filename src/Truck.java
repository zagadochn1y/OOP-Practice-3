// Author: Maidankhan Adilet, group SE-2605
// INHERITANCE: a Truck is a Vehicle.
public class Truck extends Vehicle {
    private final int capacityKg;

    public Truck(String brand, int year, int capacityKg) {
        super(brand, year);
        this.capacityKg = capacityKg;
    }

    @Override
    public void move() {
        System.out.println(getBrand() + " truck is carrying up to " + capacityKg + " kg");
    }

    @Override
    public String toString() {
        return super.toString() + ", capacity: " + capacityKg + " kg";
    }
}
