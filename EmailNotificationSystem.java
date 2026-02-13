class EmailSender extends Thread {

    public void run() {
        try {
            Thread.sleep(3000); 
        } catch (Exception e) {}

        System.out.println("Email sent to customer!");
    }
}

public class EmailNotificationSystem {

    public static void main(String[] args) {

        System.out.println("Order placed successfully!");

        EmailSender email = new EmailSender();
        email.start();

        System.out.println("Order confirmation displayed to user.");
    }
}
