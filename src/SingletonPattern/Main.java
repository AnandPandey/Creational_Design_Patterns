package SingletonPattern;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        // Module A — shared singletons
        AppLogger loggerA = AppLogger.getInstance("app.log");
        AppConfig configA = AppConfig.INSTANCE;
        loggerA.info("Module A started");
        loggerA.info("DB: " + configA.get("db.host"));
        configA.set("app.debug", "true");

        // Module B — same instances as A
        AppLogger loggerB = AppLogger.getInstance("app.log");
        AppConfig configB = AppConfig.INSTANCE;
        loggerB.info("Module B started");
        loggerB.info("Debug: " + configB.get("app.debug"));

        System.out.println("\nA count: " + loggerA.getLogCount());
        System.out.println("B count: " + loggerB.getLogCount());

        System.out.println("A debug: " + configA.get("app.debug"));
        System.out.println("B debug: " + configB.get("app.debug"));

        System.out.println("\nSame logger instance: " + (loggerA == loggerB));
        System.out.println("Same config instance: " + (configA == configB));

        // Task 5: Uncomment the next line — compilation fails with:
        // "AppLogger(String) has private access in AppLogger"
        // new AppLogger("extra.log");

        // Bonus: two threads must observe the identical reference (==)
        final AppLogger[] captured = new AppLogger[2];
        Thread t1 = new Thread(() -> captured[0] = AppLogger.getInstance("app.log"));
        Thread t2 = new Thread(() -> captured[1] = AppLogger.getInstance("app.log"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("\nThread1 vs Thread2 same AppLogger ref (==): " + (captured[0] == captured[1]));
    }
}
