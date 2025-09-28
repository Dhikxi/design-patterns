package patterns.structural.decorator;

public class DecoratorDemo {
    public static void main(String[] args) {
        // Start with base service
        MessageService basic = new BasicMessageService();

        // Wrap with multiple decorators
        MessageService decorated = new LoggingDecorator(
                                    new EmojiDecorator(
                                     new PriorityDecorator(basic, "High")));

        // Send message
        decorated.send("Hello Placement Team");
    }
}
