package design_patterns_in_java;

public class Logger {

    private static Logger logger;

    private Logger() {

    }

    public void info(String message) {
        System.out.println("[INFO] " + message);
    }

    public void warning(String message) {
        System.out.println("[WARNING] " + message);
    }

    public void error(String message) {
        System.out.println("[ERROR] " + message);
    }

    public static Logger getInstance() {
        if (logger == null) {
            logger = new Logger();
        }
        return logger;
    }

    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.info("Application started");
        logger2.warning("Low memory");
        logger1.error("Database connection failed");

        System.out.println(logger1 == logger2);
    }
}
