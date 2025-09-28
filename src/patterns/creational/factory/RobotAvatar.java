package patterns.creational.factory;

public class RobotAvatar implements Avatar {
    @Override
    public void assemble() {
        System.out.println("Assembling Robot Avatar with metal body and sensors...");
    }

    @Override
    public String type() {
        return "Robot";
    }
}
