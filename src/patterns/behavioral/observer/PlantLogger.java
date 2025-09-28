package patterns.behavioral.observer;

public class PlantLogger implements PlantObserver {
    @Override
    public void update(SensorReading reading) {
        System.out.println("[Logger] Saved reading: " + reading);
    }
}
