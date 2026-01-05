package producerconsumer;

public class ProducerConsumerLearning {
    public static void main(String[] args){
        SharedResource obj = new SharedResource(3);

        Thread producerThread = new Thread(() -> {
           try{
               for(int i=0;i<6;i++){
                   obj.produce(i);
               }
           } catch (Exception e){
               //Exception handling
           }
        });

        Thread consumerThread = new Thread(() -> {
           try{
               for(int i=0;i<6;i++){
                   obj.consumer();
               }
           }catch (Exception e){
               //Do something
           }
        });


        consumerThread.start();
        producerThread.start();
    }
}
