public class ConfigurationManager {
    private static ConfigurationManager instance;
    private String appName = "NotifyApp";

    private ConfigurationManager() {}

    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) instance = new ConfigurationManager();
        return instance;
    }

    public String getAppName() { return appName; }
}