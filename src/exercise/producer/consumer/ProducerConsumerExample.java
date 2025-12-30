package exercise.producer.consumer;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerExample {

    public final static Queue<String> queue = new LinkedList<>();
    public static void main(String[] args) {
        Thread producer = new Thread(new Producer(queue, 10, "test"));
        Thread consumer = new Thread(new Consumer(queue, 10));
        producer.start();
        consumer.start();
    }
}
