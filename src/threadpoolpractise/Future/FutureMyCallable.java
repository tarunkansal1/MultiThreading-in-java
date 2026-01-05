package threadpoolpractise.Future;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class FutureMyCallable {
    public static void main(String[] args){

        ThreadPoolExecutor executor = new ThreadPoolExecutor(1,1,1, TimeUnit.HOURS,new ArrayBlockingQueue<>(2));

        Future<List<Integer>> future = executor.submit(() -> {
            List<Integer> list = new ArrayList<>();
            list.add(300);
            return list;
        });

        try{
            List<Integer> Futurelist = future.get();
            System.out.println(Futurelist.get(0));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        executor.shutdown();
    }
}
