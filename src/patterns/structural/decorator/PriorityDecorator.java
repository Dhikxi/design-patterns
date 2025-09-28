package patterns.structural.decorator;

public class PriorityDecorator extends MessageDecorator {
    private final String level;

    public PriorityDecorator(MessageService wrappee, String level) {
        super(wrappee);
        this.level = level;
    }

    @Override
    public void send(String msg) {
        String newMsg = "[PRIORITY-" + level.toUpperCase() + "] " + msg;
        super.send(newMsg);
    }
}
