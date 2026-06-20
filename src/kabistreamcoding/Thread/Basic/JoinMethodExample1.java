package kabistreamcoding.Thread.Basic;

public class JoinMethodExample1 {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread( () -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("T1: " + i);
            }
        });

        t1.start();
        t1.join(); // Wait for t1 to finish before proceeding
        System.out.println("Main thread finished");
    }
}
