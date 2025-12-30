package exercise.deadlock;

import java.util.concurrent.locks.Lock;

public class Test {

    public static void main(String[] args) {

        Object lock1 = new Object();
        Object lock2 = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (lock1){
                System.out.print("Acquired lock 1");
                try {
                    Thread.sleep(1000);

                }catch (Exception e) {
                    System.out.print("eror");
                }
                synchronized (lock2) {
                    System.out.print("Acquired lock 2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2){
                System.out.print("Acquired lock 2");
                try {
                    Thread.sleep(1000);

                }catch (Exception e) {
                    System.out.print("eror");
                }
                synchronized (lock1) {
                    System.out.print("Acquired lock 1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
