import java.util.concurrent.*;

public class FileProcessingSystem {

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            int fileNo = i;

            pool.submit(() -> {
                System.out.println("Processing File " + fileNo +
                        " by " + Thread.currentThread().getName());

                try {
                    Thread.sleep(3000); 
                } catch (Exception e) {}

                System.out.println("Completed File " + fileNo);
            });
        }

        pool.shutdown();
        System.out.println("All tasks submitted. Waiting to finish...");
    }
}
