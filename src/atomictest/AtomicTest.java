package atomictest;

public class AtomicTest {
    public static void main(String [] args){
        SharedResource obj = new SharedResource();

        Thread t1 = new Thread(() -> {
           for(int i=0;i<1000000;i++){
               obj.increment();
           }
        });

        Thread t2 = new Thread(() -> {
            for (int i=0;i<1000000;i++){
                obj.increment();
            }
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        } catch (Exception e) {
            // Do something
        }
        System.out.println(obj.getCounter());
    }
}
