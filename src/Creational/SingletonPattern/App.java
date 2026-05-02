package Creational.SingletonPattern;

public class App {
    public static void main(String[] args) {
        Runnable task = () -> {
            Logger log = Logger.getLogger();
            log.info("Logging from thread");
        };

        // Create threads
        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        Thread thread3 = new Thread(task, "Thread-3");

        // Start threads
        thread1.start();
        thread2.start();
        thread3.start();

        // Wait for all threads to finish
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Logger.getLogger().info(e.getMessage());
        }

        System.out.println("All threads finished");

    }
}
