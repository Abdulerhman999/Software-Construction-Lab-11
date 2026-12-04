import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class LabTask3 {
    public static void main(String[] args) throws InterruptedException {
        // Thread-safe list suitable for concurrent reads and writes
        List<String> sharedLogList = new CopyOnWriteArrayList<>();

        // Writer task adding items concurrently
        Runnable writerTask = () -> {
            String threadName = Thread.currentThread().getName();
            for (int i = 1; i <= 3; i++) {
                String entry = threadName + "-Record-" + i;
                sharedLogList.add(entry);
                System.out.println("[WRITE] " + entry);
                try {
                    Thread.sleep(40);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        // Reader task iterating over the list while writes are happening
        Runnable readerTask = () -> {
            String threadName = Thread.currentThread().getName();
            for (int i = 1; i <= 3; i++) {
                System.out.println("[READ by " + threadName + "] Current List: " + sharedLogList);
                try {
                    Thread.sleep(60);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Thread writer1 = new Thread(writerTask, "Writer-1");
        Thread writer2 = new Thread(writerTask, "Writer-2");
        Thread reader1 = new Thread(readerTask, "Reader-1");

        writer1.start();
        writer2.start();
        reader1.start();

        writer1.join();
        writer2.join();
        reader1.join();

        System.out.println("\nFinal Shared List Size: " + sharedLogList.size());
        System.out.println("Final Shared List Contents: " + sharedLogList);
    }
}