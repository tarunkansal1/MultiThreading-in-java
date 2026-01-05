package threadpoolpractise.Future;

import java.util.ArrayList;
import java.util.List;

public class FutureMyRunnable implements Runnable{

    List<Integer> list = new ArrayList<>();

    FutureMyRunnable(List<Integer> list){
        this.list = list;
    }
    @Override
    public void run() {
        list.add(300);

    }
}
