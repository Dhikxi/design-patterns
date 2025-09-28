package patterns.creational.factory;

public class AvatarFactory {
    public static Avatar getAvatar(String kind) {
        switch (kind.toLowerCase()) {
            case "human": return new HumanAvatar();
            case "robot": return new RobotAvatar();
            case "animal": return new AnimalAvatar();
            default: throw new IllegalArgumentException("Unknown avatar type: " + kind);
        }
    }
}
