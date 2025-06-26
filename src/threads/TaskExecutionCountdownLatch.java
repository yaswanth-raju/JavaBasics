package threads;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskExecutionCountdownLatch {
    public static void main(String[] args) {
        int syncTasks = 6;
        CountDownLatch latch = new CountDownLatch(syncTasks);
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Submitting 6 synchronous tasks
        for (int i = 1; i <= syncTasks; i++) {
            executor.submit(() -> {
                try {
                    System.out.println(Thread.currentThread().getName() + " executing sync task");
                    Thread.sleep(1000); // Simulating task execution
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                    System.out.println("LAtch -->"+latch.getCount());
                }
            });
        }

        // Submitting the final sync task which should execute after completion of the 6 tasks
        executor.submit(() -> {
            try {
                latch.await(); // Waits until all 6 tasks are done
                System.out.println(Thread.currentThread().getName() + " executing final sync task");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        executor.shutdown();
    }
}