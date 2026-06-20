package kabistreamcoding.Thread.Basic;

public class ThreadByJava8 {
    public static void main(String[] args) {

        Thread t1 = new Thread(
                () -> {
                         System.out.println("Runnable using lambda: " + Thread.currentThread().getName());
                }
        );

        t1.start();
    }
}
