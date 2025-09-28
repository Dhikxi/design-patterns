package patterns.creational.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        // Get singleton instance in two places
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        // Show both are same object
        System.out.println("Config1 app name: " + config1.getAppName());
        System.out.println("Config2 app name: " + config2.getAppName());

        // Change value from one reference
        config1.setAppName("SmartInterviewPrep");

        // Both reflect the same change
        System.out.println("After update:");
        System.out.println("Config1 app name: " + config1.getAppName());
        System.out.println("Config2 app name: " + config2.getAppName());

        // Verify object identity
        System.out.println("Are both objects same? " + (config1 == config2));
    }
}
