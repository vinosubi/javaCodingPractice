package kabistreamcoding.Thread.Synchronization;

class SharedBuffer {
    private int data;
    private boolean hasData = false;

    // Producer
    synchronized void produce(int value) throws InterruptedException {
        while (hasData) {
            wait(); // wait until data is consumed
        }

        data = value;
        hasData = true;
        System.out.println("Produced: " + value);

        notify(); // wake consumer
    }

    // Consumer
    synchronized void consume() throws InterruptedException {
        while (!hasData) {
            wait(); // wait until data is available
        }

        System.out.println("Consumed: " + data);
        hasData = false;

        notify(); // wake producer
    }
}

public class WaitNotifyNotifyAllExample {
    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {}
        });

        producer.start();
        consumer.start();

    }
}
