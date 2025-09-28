package patterns.structural.decorator;

public class LoggingDecorator extends MessageDecorator {
    public LoggingDecorator(MessageService wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String msg) {
        System.out.println("[LOG] Sending message: " + msg);
        super.send(msg);
    }
}
