package patterns.behavioral.strategy;

// Strategy interface
public interface StudyStrategy {
    void start(int minutes);  // every strategy defines how to study
    String name();
}
