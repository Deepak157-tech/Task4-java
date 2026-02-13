import java.util.concurrent.*;

class Account {
    int balance = 2000;

    synchronized void withdraw(int amount) {
        balance -= amount;
        System.out.println(Thread.currentThread().getName()
                + " Balance: " + balance);
    }
}

public class ATM {

    public static void main(String[] args) {

        Account acc = new Account();
        ExecutorService pool = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 5; i++)
            pool.submit(() -> acc.withdraw(500));

        pool.shutdown();
    }
}
