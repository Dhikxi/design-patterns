package patterns.behavioral.observer;

public class SensorReading {
    private final double moisture;
    private final double temp;

    public SensorReading(double moisture, double temp) {
        this.moisture = moisture;
        this.temp = temp;
    }

    public double getMoisture() { return moisture; }
    public double getTemp() { return temp; }

    @Override
    public String toString() {
        return "moist=" + moisture + ", temp=" + temp;
    }
}
