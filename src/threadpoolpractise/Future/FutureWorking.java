package threadpoolpractise.Future;

import java.util.concurrent.*;

public class FutureWorking {
    public static void  main(String[] args){
        ThreadPoolExecutor executor = new ThreadPoolExecutor(1,1,1, TimeUnit.HOURS,new ArrayBlockingQueue<>(2));

        Future<?> obj = executor.submit(() -> {
            try {
                Thread.sleep(7000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
           System.out.println("This task has been executed by thread: " + Thread.currentThread().getName());
        });

        System.out.println("Is task done? " + obj.isDone());

        try{
            obj.get(2,TimeUnit.SECONDS);
        }catch (TimeoutException e){
            System.out.println("Timeout Execption has occured");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try{
            obj.get();
        }catch(Exception e){
            // Something
        }

        System.out.println("Is task Done?" + obj.isDone());
        System.out.println("Was task cancelled? " + obj.isCancelled());

        executor.shutdown();
    }
}
