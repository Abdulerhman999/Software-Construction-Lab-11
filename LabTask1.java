// Approach 1: Extending the Thread class
class NumberPrinterThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number Thread: " + i);
            try {
                Thread.sleep(50); // Pause slightly to observe thread interleaving
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

// Approach 2: Implementing the Runnable interface
class SquarePrinterRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square Thread: " + (i * i));
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class LabTask1 {
    public static void main(String[] args) {
        Thread thread1 = new NumberPrinterThread();
        Thread thread2 = new Thread(new SquarePrinterRunnable());

        // Start both threads concurrently
        thread1.start();
        thread2.start();
    }
}