package patterns.behavioral.strategy;

public class StudySession {
    private StudyStrategy strategy;

    public StudySession(StudyStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(StudyStrategy strategy) {
        this.strategy = strategy;
    }

    public void begin(int minutes) {
        System.out.print("Using " + strategy.name() + " -> ");
        strategy.start(minutes);
    }
}
