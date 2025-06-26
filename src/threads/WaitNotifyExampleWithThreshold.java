package threads;

import java.util.LinkedList;
import java.util.Queue;



public class WaitNotifyExampleWithThreshold {
    static class SharedResource {
        private int MAX_PACKETS_SIZE=3;
        private Queue<Integer> packets=new LinkedList<>();

        public synchronized void produce(int value) {

            while (packets.size()==MAX_PACKETS_SIZE) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            packets.add(value);

            System.out.println("Produced: " + value);
            notify();
        }

        public synchronized int consume() {
            while (packets.isEmpty()) {
                try {
//                System.out.println("Nothing to consume waiting for packet");
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            int latestpacket=packets.peek();
            System.out.println("Consumed: " + latestpacket);
            packets.poll();

            notify();
            return latestpacket;
        }
    }

    static class Producer implements Runnable {
        private SharedResource resource;

        public Producer(SharedResource resource) {
            this.resource = resource;
        }

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                resource.produce(i);
            }
        }
    }

    static class Consumer implements Runnable {
        private SharedResource resource;

        public Consumer(SharedResource resource) {
            this.resource = resource;
        }

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                resource.consume();
            }
        }
    }
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        Thread producerThread = new Thread(new Producer(resource));
        Thread consumerThread = new Thread(new Consumer(resource));
        consumerThread.start();

        producerThread.start();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
