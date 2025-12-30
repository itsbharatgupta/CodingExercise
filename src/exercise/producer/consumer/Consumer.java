package exercise.producer.consumer;

import java.util.Queue;

public class Consumer implements Runnable{
    final Queue<String> queue;
    int CAPACITY;
    public Consumer(Queue<String> queue, final int CAPACITY) {
        this.queue = queue;
        this.CAPACITY = CAPACITY;
    }

    @Override
    public void run() {
        int count =0;
        while (true) {
            synchronized (queue) {
                while(queue.isEmpty()){
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println("Consumed: "+ queue.poll());
                ++count;
                queue.notify();
            }
        }

    }
}
