package patterns.behavioral.observer;

public class ObserverDemo {
    public static void main(String[] args) throws Exception {
        PlantSensor sensor = new PlantSensor();

        MobileDisplay mobile = new MobileDisplay("Alice");
        AutoWaterPump pump = new AutoWaterPump(35.0); // threshold
        PlantLogger logger = new PlantLogger();

        sensor.subscribe(mobile);
        sensor.subscribe(pump);
        sensor.subscribe(logger);

        System.out.println("-- First Reading --");
        sensor.newReading(new SensorReading(40.0, 25.0));

        Thread.sleep(500); // pause
        System.out.println("-- Second Reading --");
        sensor.newReading(new SensorReading(30.0, 24.5)); // triggers pump
    }
}
