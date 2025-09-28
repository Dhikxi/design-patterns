package patterns.behavioral.observer;

public class MobileDisplay implements PlantObserver {
    private final String owner;

    public MobileDisplay(String owner) {
        this.owner = owner;
    }

    @Override
    public void update(SensorReading reading) {
        System.out.println("[MobileDisplay " + owner + "] -> " + reading);
    }
}
