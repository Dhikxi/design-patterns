package patterns.behavioral.strategy;

public class StrategyDemo {
    public static void main(String[] args) {
        // Start with Pomodoro
        StudySession session = new StudySession(new PomodoroStrategy());
        session.begin(25);

        // Switch to Deep Focus
        session.setStrategy(new DeepFocusStrategy());
        session.begin(50);

        // Switch to Quick Revision
        session.setStrategy(new QuickRevisionStrategy());
        session.begin(15);
    }
}
