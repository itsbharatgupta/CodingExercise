package exercise.producer.consumer;

import java.util.Queue;

public class Producer  implements Runnable{
    final Queue<String> queue;
    int CAPACITY;
    String value;
    public Producer(Queue<String> queue, final int CAPACITY, String value) {
        this.queue = queue;
        this.CAPACITY = CAPACITY;
        this.value = value;
    }

    @Override
    public void run() {
        int count = 0;
        while (true) {
            synchronized (queue) {
                while(queue.size() == CAPACITY){
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                String e = value + " - " + count;
                queue.add(e);
                ++count;
                System.out.println("Produced: "+ e);
                queue.notify();
            }
        }

    }
}
