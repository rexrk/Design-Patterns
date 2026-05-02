package Creational.SingletonPattern;
import java.time.Instant;

/*
    Example for singleton pattern class
*/
public class Logger {
   // Private constructor so nobody can instantiate the class.
    private Logger() {
        // to prevent instantiating by Reflection call
        if(logger != null) throw new IllegalStateException("Already initialized.");

    }

    private static volatile Logger logger;
    public static Logger getLogger() {
        // local variable increases performance by 25 percent
        Logger result = logger;

        if(result == null) {
            synchronized (Logger.class) {
                result = logger;
                if(result == null) {
                    result = new Logger();
                    logger = result;
                }
            }

        }
        return result;
    }

    public void info(String message) {
        System.out.println(
                "[Info] : " +
                        Thread.currentThread().getName() + " : " +
                        Instant.now() + " : " +
                        this.hashCode() + " : " +
                        message
        );
    }
}
