package MasteringAbtractionAndInterfaces.Interface;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Bird bird = new Bird();
        Animal animal = bird;
        FlightEnabled flier = bird;
        Trackable track = bird;

        Truck truck = new Truck();
        truck.track();
        doFlyStuff(flier);
//        flier.move();
//        track.move();

        double kmsTraveled = 100;
        double milesTraveled = kmsTraveled * FlightEnabled.KM_TO_MILES;
        System.out.printf("The truck traveled %.2f km or %.2f miles%n",
                kmsTraveled, milesTraveled);

        //so a List is an Interface by java and those using it implement it
        List<FlightEnabled> betterFliers = new LinkedList<>();
        betterFliers.add(bird);

        LinkedList<FlightEnabled> fliers = new LinkedList<>();
        fliers.add(bird);
        //
        ArrayList<FlightEnabled> arFliers = new ArrayList<>();
        triggerFliers(arFliers);
        flyFliers(arFliers);
        landFliers(arFliers);


        triggerFliers(fliers);
        flyFliers(fliers);
        landFliers(fliers);

        triggerFliers(betterFliers);
        flyFliers(betterFliers);
        landFliers(betterFliers);


    }
    public static void doFlyStuff(FlightEnabled flier){
        flier.takeOff();
        flier.fly();
        if (flier instanceof Trackable tracked){
            tracked.track();
        }
        flier.land();
    }
    private static void triggerFliers(List<FlightEnabled> fliers){
        for (FlightEnabled flier : fliers){
            flier.takeOff();
        }
    }

    private static void flyFliers(List<FlightEnabled> fliers){
        for (FlightEnabled flier : fliers){
            flier.fly();
        }
    }

    private static void landFliers(List<FlightEnabled> fliers){
        for (FlightEnabled flier : fliers){
            flier.land();
        }
    }
}
