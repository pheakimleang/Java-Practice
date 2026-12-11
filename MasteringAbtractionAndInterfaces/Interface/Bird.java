package MasteringAbtractionAndInterfaces.Interface;

public class Bird extends Animal implements FlightEnabled, Trackable{

    @Override
    public void move() {
        System.out.println("Flap Wings");
    }

    @Override
    public void takeOff() {
        System.out.println(getClassName() + " is taking off");
    }

    @Override
    public void land() {
        System.out.println(getClassName() + " is landing");
    }

    @Override
    public void fly() {
        System.out.println(getClassName() + " is flying");
    }

    @Override
    public void track() {
        System.out.println(getClassName() + " coordinate recorded");
    }
}
