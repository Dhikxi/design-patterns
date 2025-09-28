package patterns.structural.decorator;

public abstract class MessageDecorator implements MessageService {
    protected final MessageService wrappee;

    public MessageDecorator(MessageService wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void send(String msg) {
        wrappee.send(msg); // default just passes message
    }
}
