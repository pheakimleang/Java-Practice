package Thread;

public class Multithreading02 extends Thread{
    @Override
    public void run(){
        for(int i = 1; i<= 100;i++){
            System.out.println("Thread: " + i + " running...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
        }
    }
}
