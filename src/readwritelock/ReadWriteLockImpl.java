package readwritelock;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockImpl {
    public static void main(String args[]){
        SharedResource obj = new SharedResource();
        SharedResource obj2 = new SharedResource();

        ReadWriteLock lock = new ReentrantReadWriteLock();

        Thread t1 = new Thread(() -> {
            obj.producer(lock);
        });

        Thread t2 = new Thread(() -> {
           obj.producer(lock);
        });


        Thread t3 = new Thread(() -> {
           obj2.consume(lock);
        });

        t1.start();
        t2.start();
        t3.start();

    }
}
