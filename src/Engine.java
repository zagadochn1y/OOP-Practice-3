// Author: Maidankhan Adilet, group SE-2605
// COMPOSITION: Engine is a part of Car.
public class Engine {
    private final int horsePower;
    private boolean running;

    public Engine(int horsePower) {
        this.horsePower = horsePower;
    }

    public void start() {
        running = true;
        System.out.println("Engine started");
    }

    public void stop() {
        running = false;
        System.out.println("Engine stopped");
    }

    public boolean isRunning() {
        return running;
    }

    @Override
    public String toString() {
        return horsePower + " hp";
    }
}
