package kabistreamcoding.Thread.Basic;

class MyRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Thread is running : " + Thread.currentThread().getName());
    }
}

public class ThreadType2 {
    public static void main(String[] args) {

        MyRunnable myRunnable = new MyRunnable();
        Thread t1 = new Thread(myRunnable);
        t1.start(); // start thread

    }
}
