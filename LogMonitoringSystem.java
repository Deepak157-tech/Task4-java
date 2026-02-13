class LogScanner extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Scanning logs... Cycle " + i);
            try {
                Thread.sleep(5000);
            } catch (Exception e) {}
        }
        System.out.println("Scanning Finished");
    }
}

public class LogMonitoringSystem {

    public static void main(String[] args) throws Exception {

        LogScanner t = new LogScanner();

        System.out.println("Before Start: " + t.getState());

        t.start();

        Thread.sleep(2000);
        System.out.println("During Execution: " + t.getState());

        t.join();

        System.out.println("After Completion: " + t.getState());
    }
}


