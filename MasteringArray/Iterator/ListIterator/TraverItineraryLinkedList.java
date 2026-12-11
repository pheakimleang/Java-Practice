package MasteringArray.Iterator.ListIterator;

import java.util.LinkedList;
import java.util.Scanner;

public class TraverItineraryLinkedList {
    public record Place(String name, int distance){
        @Override
        public String toString() {
            return String.format("%s (%d)", name, distance);
        }
    }
    public static void main(String[] args){
        LinkedList<Place> placeToVisit = new LinkedList<>();
        Place berlin = new Place("berlin", 9000);
        addPlace(placeToVisit, berlin);

        Place hamburg = new Place("hamburg", 9300);
        addPlace(placeToVisit, hamburg);

        Place munich = new Place("munich", 8900);
        addPlace(placeToVisit, munich);

        Place cologne = new Place("cologne", 9200);
        addPlace(placeToVisit, cologne);

        Place frankfurt = new Place("frankfurt", 9100);
        addPlace(placeToVisit, frankfurt);

        Place stuttgart = new Place("stuttgart", 9000);
        addPlace(placeToVisit, stuttgart);

        Place dusseldorf = new Place("dusseldorf", 9250);
        addPlace(placeToVisit, dusseldorf);

        Place leipzig = new Place("leipzig", 9000);
        addPlace(placeToVisit, leipzig);

        Place dortmund = new Place("dortmund", 9250);
        addPlace(placeToVisit, dortmund);

        Place dresden = new Place("dresden", 8950);
        addPlace(placeToVisit, dresden);

        System.out.println(placeToVisit);

        var iterator = placeToVisit.listIterator();
        Scanner scanner = new Scanner(System.in);
        boolean quitLoop = false;
        boolean forward = true;
        printMenu();
        while(!quitLoop){
            if (!iterator.hasPrevious()){
                System.out.println("Originating : " + iterator.next());
                forward = true;
            }
            if (!iterator.hasNext()){
                System.out.println("Final : " + iterator.previous());
                forward = false;
            }
            System.out.print("Enter Value: ");
            String menuItem = scanner.nextLine().toUpperCase().substring(0, 1);
            switch (menuItem){
                case "F":
                    System.out.println("User wants to go forward");
                    if (!forward){ // Reversing Direction // if forward == false;
                        forward = true;
                        if (iterator.hasNext()){
                            iterator.next(); // Adjust position forward
                        }
                    }
                    if (iterator.hasNext()){
                        System.out.println(iterator.next());
                    }
                    break;
                case "B":
                    System.out.println("User wants to go Backward");
                    if (forward){ // Reversing Direction // if forward == true;
                        forward = false;
                        if (iterator.hasPrevious()){
                            iterator.previous(); // Adjust position forward
                        }
                    }
                    if (iterator.hasPrevious()){
                        System.out.println(iterator.previous());
                    }
                    break;
                case "M":
                    printMenu();
                    break;
                case "L":
                    System.out.println(placeToVisit);
                    break;
                default :
                    quitLoop = true;
                    break;
            }
        }
        System.out.println("-".repeat(30));
        System.out.print("Application Exiting...");

    }
    public static void addPlace(LinkedList<Place> list, Place place){
            if (list.contains(place)){
            System.out.println("Found Duplicate: " + place);
            return;
        }
        for (Place p : list){
            if (p.name().equalsIgnoreCase(place.name)){
                System.out.println("Found Duplicate: " + place);
                return;
            }
        }
        int matchIndex = 0;
        for (var placeList : list){
            if (place.distance() < placeList.distance()){
                list.add(matchIndex, place);
                return;
            }
            matchIndex++;
        }
        list.add(place);
    }
    public static void printMenu(){
        System.out.println("""
                Available action (select word or letter)
                (F)orwad
                (B)ackward
                (L)ist Places
                (M)enu
                (Q)uit""");
    }
}