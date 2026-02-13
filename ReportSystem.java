class Report extends Thread {
    private String name;

    Report(String name) {
        this.name = name;
    }

    public void run() {
        System.out.println(name + " generating...");
    }
}

public class ReportSystem {
    public static void main(String[] args) throws Exception {
        Report r1 = new Report("Sales");
        Report r2 = new Report("Inventory");
        Report r3 = new Report("Profit");

        r1.start();
        r2.start();
        r3.start();

        r1.join();
        r2.join();
        r3.join();

        System.out.println("All reports completed");
    }
}

