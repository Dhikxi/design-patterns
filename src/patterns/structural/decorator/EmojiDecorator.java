package patterns.structural.decorator;

public class EmojiDecorator extends MessageDecorator {
    public EmojiDecorator(MessageService wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String msg) {
        String newMsg = msg + " 😊✨";
        super.send(newMsg);
    }
}
