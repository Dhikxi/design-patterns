package patterns.creational.factory;

public class HumanAvatar implements Avatar {
    @Override
    public void assemble() {
        System.out.println("Assembling Human Avatar with face, hands, legs...");
    }

    @Override
    public String type() {
        return "Human";
    }
}
