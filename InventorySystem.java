class Inventory {
    private int stock = 10;

    public void update() {
        synchronized (this) {
            stock--;
            System.out.println("Stock left: " + stock);
        }
        System.out.println("Logging update...");
    }
}

public class InventorySystem {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        Runnable task = inv::update;

        new Thread(task).start();
        new Thread(task).start();
    }
}
