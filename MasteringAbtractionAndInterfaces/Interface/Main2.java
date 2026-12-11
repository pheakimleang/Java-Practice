package MasteringAbtractionAndInterfaces.Interface;

public class Main2 {
    public static void main(String[]args){
        Jet jet = new Jet();
        doFlyStuff(jet);
        System.out.println("-".repeat(30));
        FlightStages lanuch = FlightStages.LAUNCH;
        lanuch.printTest();

//        OrbitEarth.log("Testing" + new Satellite());
        System.out.println("-".repeat(30));
        orbit(new Satellite());
    }
    private static void doFlyStuff(FlightEnabled flier){
        flier.takeOff();
        flier.transition(FlightStages.LAUNCH);
        flier.fly();
        if (flier instanceof Trackable tracked){
            tracked.track();
        }
        flier.land();
    }

    private static void orbit(OrbitEarth flier){
        flier.takeOff();
        flier.fly();
        flier.land();
    }
}
