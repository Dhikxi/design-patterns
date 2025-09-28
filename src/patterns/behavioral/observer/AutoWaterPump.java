package patterns.behavioral.observer;

public class AutoWaterPump implements PlantObserver {
    private final double threshold;

    public AutoWaterPump(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public void update(SensorReading reading) {
        if (reading.getMoisture() < threshold) {
            System.out.println("[AutoPump] Moisture " + reading.getMoisture() + " -> PUMP ON");
        } else {
            System.out.println("[AutoPump] Moisture " + reading.getMoisture() + " -> Pump off");
        }
    }
}
