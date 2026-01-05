package producerconsumer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {
    Queue<Integer> queue;
    int bufferSize;

    SharedResource(int size){
        queue = new LinkedList<>();
        this.bufferSize = size;
    }

    public synchronized void produce(int i) throws Exception{
        while(bufferSize == queue.size()){
            System.out.println("Buffer is full and waiting");
            wait();
        }
        System.out.println("Produced item: " + i);
        queue.add(i);
        notify();
    }

    public synchronized void consumer() throws Exception{
        while(queue.isEmpty()){
            System.out.println("Queue empty and waiting");
            wait();
        }
        int item = queue.poll();
        System.out.println("consumed item: " + item);
        notify();
    }
}
