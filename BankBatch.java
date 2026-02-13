import java.util.concurrent.*;

public class BankBatch {

    public static void main(String[] args) throws Exception {

        ExecutorService pool = Executors.newFixedThreadPool(3);

        Future<Double> f1 = pool.submit(() -> 10000 * 0.05);
        Future<Double> f2 = pool.submit(() -> 20000 * 0.05);
        Future<Double> f3 = pool.submit(() -> 30000 * 0.05);

        System.out.println("Interest 1: " + f1.get());
        System.out.println("Interest 2: " + f2.get());
        System.out.println("Interest 3: " + f3.get());

        pool.shutdown();
    }
}
