// Author: Maidankhan Adilet, group SE-2605
// INHERITANCE: a Car is a Vehicle.
public class Car extends Vehicle {
    // COMPOSITION: the car creates and owns its engine, and it cannot be replaced.
    private final Engine engine;

    // AGGREGATION: the driver is created outside and can be changed or absent.
    private Driver driver;

    public Car(String brand, int year, int horsePower) {
        super(brand, year);
        this.engine = new Engine(horsePower);
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void start() {
        engine.start();
    }

    public void stop() {
        engine.stop();
    }

    @Override
    public void move() {
        if (driver == null) {
            System.out.println(getBrand() + " cannot move without a driver");
        } else if (!engine.isRunning()) {
            System.out.println(getBrand() + " cannot move: the engine is off");
        } else {
            System.out.println(driver.getName() + " is driving " + getBrand());
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", engine: " + engine;
    }
}
