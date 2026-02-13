public class Deadlock {

    static Object A = new Object();
    static Object B = new Object();

    public static void main(String[] args) {

        Runnable task = () -> {
            synchronized (A) {
                System.out.println(Thread.currentThread().getName() + " locked A");
                try { Thread.sleep(1000); } catch (Exception e) {}
                synchronized (B) {
                    System.out.println(Thread.currentThread().getName() + " locked B");
                }
            }
        };

        new Thread(task, "Thread1").start();
        new Thread(task, "Thread2").start();
    }
}
