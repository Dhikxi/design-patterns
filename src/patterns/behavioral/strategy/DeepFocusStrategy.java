package patterns.behavioral.strategy;

public class DeepFocusStrategy implements StudyStrategy {
    @Override
    public void start(int minutes) {
        System.out.println("Deep Focus: study " + minutes + " min without interruption");
    }

    @Override
    public String name() {
        return "DeepFocus";
    }
}

