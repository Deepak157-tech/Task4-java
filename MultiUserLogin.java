class LoginThread extends Thread {
    public void run() {
        System.out.println(getName() + " Login Started");
        try {
            Thread.sleep(2000);
        } catch (Exception e) {}
        System.out.println(getName() + " Login Successful");
    }
}

public class MultiUserLogin {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            LoginThread t = new LoginThread();
            System.out.println("Before: " + t.getState());
            t.start();
            System.out.println("After: " + t.getState());
        }
    }
}
