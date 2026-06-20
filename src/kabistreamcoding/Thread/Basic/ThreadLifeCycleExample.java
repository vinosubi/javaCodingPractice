package kabistreamcoding.Thread.Basic;

//A thread goes through these stages:

    //New → Created but not started
    //Runnable → Ready to run (start() called)
    //Running → Currently executing
    //Waiting / Timed Waiting → Sleeping or waiting
    //Terminated → Finished execution

public class ThreadLifeCycleExample {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread started (Running)");

            try {
                Thread.sleep(2000); // Timed Waiting
                System.out.println("Thread woke up");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Thread finished (Terminated)");
        });

        // NEW state
        System.out.println("State after creation: " + t1.getState());

        // Move to RUNNABLE
        t1.start();
        System.out.println("State after start(): " + t1.getState());

        // Give time to enter sleep
        Thread.sleep(500);
        System.out.println("State during sleep: " + t1.getState());

        // Wait for completion
        t1.join();
        System.out.println("State after completion: " + t1.getState());

    }
}
