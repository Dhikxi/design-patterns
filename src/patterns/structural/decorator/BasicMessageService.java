package patterns.structural.decorator;

public class BasicMessageService implements MessageService {
    @Override
    public void send(String msg) {
        System.out.println("Sending: " + msg);
    }
}
