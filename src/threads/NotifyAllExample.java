package threads;

class SharedLock {
    synchronized void waitForSignal() {
        try {
            System.out.println(Thread.currentThread().getName() + " is waiting...");
            wait();
            System.out.println(Thread.currentThread().getName() + " is resumed!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    synchronized void sendSignal() {
        System.out.println("Notifier is sending signal to all waiting threads...");
        notify();
        notify();
        notify();
    }
}

class Worker extends Thread {
    private final SharedLock lock;

    Worker(SharedLock lock, String name) {
        super(name);
        this.lock = lock;
    }

    public void run() {
        lock.waitForSignal();
    }
}

public class NotifyAllExample {
    public static void main(String[] args) throws InterruptedException {
        SharedLock lock = new SharedLock();

        // Create and start 3 worker threads
        for (int i = 1; i <= 3; i++) {
            new Worker(lock, "Worker-" + i).start();
            if(i==2){
                // Sleep to ensure all workers are waiting
                Thread.sleep(1000);

                // Notify all waiting threads
                lock.sendSignal();
            }
        }


    }
}
