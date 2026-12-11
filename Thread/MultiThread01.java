package Thread;
public class MultiThread01 {
    static void main(String[]args) {
        Multithreading02 myThing = new Multithreading02();
        Multithreading02 myThing2 = new Multithreading02();
        Multithreading02 myThing3 = new Multithreading02();
        Multithreading02 myThing4 = new Multithreading02();
        Multithreading02 myThing5 = new Multithreading02();
        //One Threat run
//        myThing.run();
//        myThing2.run();
        //Multithread run
        myThing.start();
        myThing2.start();
        myThing3.start();
        myThing4.start();
        myThing5.start();

    }
}
