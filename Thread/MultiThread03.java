package Thread;

public class MultiThread03 {
    public static void main(String[] args) {
        ThreadDemo threadTest01 = new ThreadDemo("threadTest-01");
        ThreadDemo threadTest02 = new ThreadDemo("threadTest-02");
        ThreadDemo threadTest03 = new ThreadDemo("threadTest-03");
        ThreadDemo threadTest04 = new ThreadDemo("threadTest-04");
        ThreadDemo threadTest05 = new ThreadDemo("threadTest-05");
        threadTest01.start();
        threadTest02.start();
        threadTest03.start();
        threadTest04.start();
        threadTest05.start();
    }
    static class ThreadDemo extends Thread{
        private Thread thread; //class
        private String threadName;
        ThreadDemo( String name){
            threadName = name;
            System.out.println("Thread: " + threadName + ", " + "State: New");
        }
        public void run(){
            System.out.println("Thread: " + threadName + ", " + "State: Running");
            for (int i = 100000000; i > 0; i--){
                System.out.println("Thread: " + threadName + ", " + i);
            }
            System.out.println("THread: " + threadName + ", " + "State: Dead");
        }
        public void start (){
            System.out.println("Thread: " + threadName + ", " + "State: Start");
            if (thread == null){
                thread = new Thread (this, threadName);
                thread.start();
            }
        }
    }
}
