package kabistreamcoding.Thread.Basic;

public class MultipleThreadUsingJava8 {
    public static void main(String[] args) {

        Thread t1 = new Thread(
                () -> {
                    System.out.println("Runnable using lambda: " + Thread.currentThread().getName());
                }
        );

        Thread t2 = new Thread(
                () -> {
                    System.out.println("Runnable using lambda: " + Thread.currentThread().getName());
                }
        );

        Thread t3 = new Thread(
                () -> {
                    System.out.println("Runnable using lambda: " + Thread.currentThread().getName());
                }
        );

        t1.start();
        t2.start();
        t3.start();

    }
}
