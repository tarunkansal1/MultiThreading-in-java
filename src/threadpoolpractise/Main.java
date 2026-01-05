package threadpoolpractise;

import java.util.concurrent.*;

public class Main {
    public static void main(String[] args){
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2,4,1,
                                        TimeUnit.HOURS,new ArrayBlockingQueue<>(2), new CustomThreadFactory(),
                                        new CustomRejectedExecutionHandler());

        for(int i=0;i<7;i++){
            int finalI = i;
            executor.submit(() -> {
                try{
                    Thread.sleep(5000);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
               System.out.println("Task: " + finalI + "Executed by thread: " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }

}
class CustomRejectedExecutionHandler implements RejectedExecutionHandler{

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        System.out.println("Task not processed + " + r.toString());
    }
}
class CustomThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable r) {
        Thread th = new Thread(r);
        th.setDaemon(false);
        th.setPriority(5);
        return th;
    }
}