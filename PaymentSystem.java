class Payment extends Thread {
    public void run() {
        try {
            int delay = (int)(Math.random() * 3000);
            Thread.sleep(delay);
            System.out.println("Payment done in " + delay + " ms");
        } catch (Exception e) {}
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        new Payment().start();
        new Payment().start();
        new Payment().start();
    }
}
