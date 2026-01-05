package readwritelock;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedResource {
    public void producer(ReadWriteLock lock){
        try {
            lock.readLock().lock();
            System.out.println("Lock acq by: " + Thread.currentThread().getName());
            Thread.sleep(8000);
        } catch (Exception e) {
            //Do something
        }
        finally {
            lock.readLock().unlock();
            System.out.println("Lock released by : " + Thread.currentThread().getName());
        }
    }

    public void consume(ReadWriteLock lock){
        try {
            lock.writeLock().lock();
            System.out.println("Lock acquired by: " + Thread.currentThread().getName());
        } catch (Exception e) {
            //Do something
        }
        finally {
            lock.writeLock().unlock();
            System.out.println("lock released by: " + Thread.currentThread().getName());
        }
    }

}
