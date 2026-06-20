package kabistreamcoding.Thread.Basic;

public class JoinMethodMultipleThread {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 running");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 running");
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Both threads finished");
    }
}
