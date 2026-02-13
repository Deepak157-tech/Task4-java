class Order implements Runnable {
    private String orderName;

    Order(String name) {
        this.orderName = name;
    }

    public void run() {
        System.out.println(orderName + " Validating...");
        System.out.println(orderName + " Payment Processing...");
        System.out.println(orderName + " Completed");
    }
}

public class OrderProcessing {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            Thread t = new Thread(new Order("Order-" + i));
            t.start();
        }
    }
}
