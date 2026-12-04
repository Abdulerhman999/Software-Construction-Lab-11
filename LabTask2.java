class SharedCounter {
    private int count = 0;

    // Synchronized method prevents race conditions by allowing one thread at a time
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

public class LabTask2 {
    public static void main(String[] args) throws InterruptedException {
        SharedCounter counter = new SharedCounter();

        Runnable incrementTask = () -> {
            for (int i = 0; i < 100; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(incrementTask, "Worker-1");
        Thread t2 = new Thread(incrementTask, "Worker-2");
        Thread t3 = new Thread(incrementTask, "Worker-3");

        t1.start();
        t2.start();
        t3.start();

        // Wait for all three threads to finish execution
        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final Counter Value: " + counter.getCount());
    }
}