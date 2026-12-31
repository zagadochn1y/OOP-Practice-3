// Author: Maidankhan Adilet, group SE-2605
// AGGREGATION: a Car has a Driver, but the Driver exists without the Car.
public class Driver {
    private final String name;

    public Driver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Driver " + name;
    }
}
