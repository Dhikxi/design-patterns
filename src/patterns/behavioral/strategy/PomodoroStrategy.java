package patterns.behavioral.strategy;

public class PomodoroStrategy implements StudyStrategy {
    @Override
    public void start(int minutes) {
        System.out.println("Pomodoro: focus " + minutes + " min, then short break");
    }

    @Override
    public String name() {
        return "Pomodoro";
    }
}
