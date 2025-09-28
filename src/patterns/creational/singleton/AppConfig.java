package patterns.creational.singleton;

// Singleton class: only one instance exists in entire app
public class AppConfig {
    // volatile ensures safe publishing across threads
    private static volatile AppConfig instance;

    private String appName;

    // private constructor prevents external new AppConfig()
    private AppConfig() {
        this.appName = "PlacementPrepApp";
    }

    // Double-checked locking: thread-safe and efficient
    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    // getters and setters
    public String getAppName() {
        return appName;
    }

    public void setAppName(String name) {
        this.appName = name;
    }
}
