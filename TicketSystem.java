class Ticket {
    private int seats = 10;

    public synchronized void book() {
        if (seats > 0) {
            seats--;
            System.out.println("Seat booked. Left: " + seats);
        } else {
            System.out.println("No seats");
        }
    }
}

public class TicketSystem {
    public static void main(String[] args) {
        Ticket t = new Ticket();
        for (int i = 0; i < 5; i++) {
            new Thread(t::book).start();
        }
    }
}

