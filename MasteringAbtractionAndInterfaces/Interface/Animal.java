package MasteringAbtractionAndInterfaces.Interface;

enum FlightStages implements Trackable {GROUNDED, LAUNCH, CRUISE, DATA_COLLECTION;

    @Override
    public void track() {
        if (this != GROUNDED){
            System.out.println("Monitoring " + this);
        }
    }

    public void printTest(){
        FlightStages[] allStage = values(); //all enum as array
        System.out.println(allStage[ordinal()]); //current ordinal usage
        System.out.println(ordinal());
    }

    public FlightStages getNextStage(){
        FlightStages[] allStage = values();
        return allStage[(ordinal() + 1) % allStage.length];
    }
}

record DragonFly(String name, String type) implements FlightEnabled {

    @Override
    public void takeOff() {

    }

    @Override
    public void land() {

    }

    @Override
    public void fly() {

    }
}

class Satellite implements OrbitEarth {

    FlightStages stage = FlightStages.GROUNDED;

    @Override
    public void achieveOrbit(){
        transition("Orbit achieved!");
    }

    @Override
    public void takeOff(){
        transition("Taking Off");
    }

    @Override
    public void fly(){
        achieveOrbit();
        transition("Data Collection while Orbiting");
    }

    @Override
    public void land(){
        transition("Landing");
    }

    public void transition(String description){
        System.out.println(description);
        stage = transition(stage);
        stage.track();
    }

}

interface OrbitEarth extends FlightEnabled{

    void achieveOrbit();

    static void log(String description){
        var today = new java.util.Date();
        System.out.println(today + ": " + description);
    }

    private void logStage(FlightStages stage, String description){
        description = stage + ": " + description;
        log(description);
    }

    @Override
    default FlightStages transition(FlightStages stage){
        FlightStages nextStage = FlightEnabled.super.transition(stage);
        logStage(stage, "Beginning Transition to " + nextStage);
        return nextStage;
    }
}

interface FlightEnabled{
    double MILES_TO_KM = 1.60934;
    double KM_TO_MILES = 0.621371;

    void takeOff();

    void land();

    void fly();

    default FlightStages transition(FlightStages stage){
//        System.out.println(STR."transition not implemented on \{this.getClass().getName()} !");
//        return null;
        FlightStages nextStage = stage.getNextStage();
        System.out.println("Transitioning from " + stage + " to " + nextStage);
        return nextStage;
    };
};

interface Trackable{
    void track();
}

public abstract class Animal {
    public abstract void move();

    public String getClassName(){
        return getClass().getSimpleName();
    }
}
