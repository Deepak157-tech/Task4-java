class Account {
    private int balance = 1000;

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " Balance: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Account acc = new Account();

        Runnable task = () -> acc.withdraw(500);

        new Thread(task).start();
        new Thread(task).start();
        new Thread(task).start();
    }
}
