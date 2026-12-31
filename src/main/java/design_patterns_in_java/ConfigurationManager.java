package design_patterns_in_java;

public class ConfigurationManager {

    private static ConfigurationManager config;

    private String databaseUrl = "jdbc:mysql://localhost:3306/shop";
    private String username = "testUser";
    private String password = "testPassword";
    private String storagePath = "C:/app/files";
    private String logLevel = "INFO";
    private String logFilePath = "C:/app/logs/app.log";

    private ConfigurationManager() {

    }

    public static ConfigurationManager getInstance() {
        if (config == null) {
            config = new ConfigurationManager();
        }
        return config;
    }

    public static ConfigurationManager getConfig() {
        return config;
    }

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getStoragePath() {
        return storagePath;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public String getLogFilePath() {
        return logFilePath;
    }

    public static void main(String[] args) {
        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();

        System.out.println(config1 == config2);
    }
}
