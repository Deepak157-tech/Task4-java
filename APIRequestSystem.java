import java.util.concurrent.*;

public class APIRequestSystem {

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 20; i++) {
            int id = i;
            pool.submit(() ->
                System.out.println(Thread.currentThread().getName() + " handling Request " + id)
            );
        }

        pool.shutdown();
    }
}
