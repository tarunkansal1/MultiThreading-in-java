package ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantPractise {
    public static void main(String[] args) {

        ReentrantLock lock = new ReentrantLock();

        SharedResource obj1 = new SharedResource();
        SharedResource obj2 = new SharedResource();
        Thread th1 = new Thread(() -> {
            obj1.producer(lock);
        });

        Thread th2 = new Thread(() -> {
            obj2.producer(lock);
        });

        th1.start();
        th2.start();
    }

}
