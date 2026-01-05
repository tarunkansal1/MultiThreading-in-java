package ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {
    //ReentrantLock lock = new ReentrantLock();

    public void producer(ReentrantLock lock){
        try{
            lock.lock();
            System.out.println("Lock Acquired bu thread: " + Thread.currentThread().getName());
            Thread.sleep(4000);
        } catch (Exception e) {
            //Do Something
        }
        finally {
            lock.unlock();
            System.out.println("Lock released by thread: " + Thread.currentThread().getName());
        }
    }
}
