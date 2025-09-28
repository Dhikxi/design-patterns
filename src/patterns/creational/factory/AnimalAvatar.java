package patterns.creational.factory;

public class AnimalAvatar implements Avatar {
    @Override
    public void assemble() {
        System.out.println("Assembling Animal Avatar with fur and tail...");
    }

    @Override
    public String type() {
        return "Animal";
    }
}
