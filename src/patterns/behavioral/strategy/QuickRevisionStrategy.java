package patterns.behavioral.strategy;

public class QuickRevisionStrategy implements StudyStrategy {
    @Override
    public void start(int minutes) {
        System.out.println("Quick Revision: revise key points for " + minutes + " min");
    }

    @Override
    public String name() {
        return "QuickRevision";
    }
}
