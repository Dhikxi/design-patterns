package patterns.behavioral.observer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class PlantSensor {
    private final List<PlantObserver> observers = new CopyOnWriteArrayList<>();

    public void subscribe(PlantObserver o) {
        observers.add(o);
    }

    public void unsubscribe(PlantObserver o) {
        observers.remove(o);
    }

    public void newReading(SensorReading r) {
        for (PlantObserver o : observers) {
            o.update(r);
        }
    }
}
