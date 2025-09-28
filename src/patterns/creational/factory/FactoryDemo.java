package patterns.creational.factory;

public class FactoryDemo {
    public static void main(String[] args) {
        Avatar a1 = AvatarFactory.getAvatar("human");
        Avatar a2 = AvatarFactory.getAvatar("robot");
        Avatar a3 = AvatarFactory.getAvatar("animal");

        System.out.println("Created: " + a1.type());
        a1.assemble();

        System.out.println("Created: " + a2.type());
        a2.assemble();

        System.out.println("Created: " + a3.type());
        a3.assemble();
    }
}
