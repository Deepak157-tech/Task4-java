import java.util.concurrent.*;

public class ScheduledCleanup {

    public static void main(String[] args) {

        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(1);

        scheduler.scheduleAtFixedRate(() ->
                System.out.println("Cleaning temp files..."),
                0, 5, TimeUnit.SECONDS);

        scheduler.schedule(() -> scheduler.shutdown(),
                15, TimeUnit.SECONDS);
    }
}
