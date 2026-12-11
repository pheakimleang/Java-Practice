package MasteringArray.LinkList;

import java.util.LinkedList;
import java.util.ListIterator;

public class Essentials {
    static void main(String[] args) {
        //default assigment
        LinkedList<String> placesToVisit1 = new LinkedList<>();
        //using var assigment
        var placesToVisit2 = new LinkedList<String>();

        placesToVisit2.add("Sydney");
        placesToVisit2.add(0, "Canberra");
        System.out.println(placesToVisit2);

        addMoreList(placesToVisit2);
        System.out.println(placesToVisit2);

//        removeElements(placesToVisit2);
//        System.out.println(placesToVisit2);

//            gettingElement(placesToVisit2);

//        printItinerary3(placesToVisit2);
        testIterator(placesToVisit2);

    }
    private static void addMoreList(LinkedList<String> list){
        //
        list.addFirst("Darwin");
        list.addLast("Hobart");
        //Queue methods
        list.offer("Melbourne");
        list.offerFirst("Brisbane");
        list.offerLast("Toowoomba");
        //Stack Methods
        list.push("Alice Springs");
    }

    private static void removeElements(LinkedList<String> list){

        list.remove(4);
        list.remove("Brisbane");

        System.out.println(list);
        String s1 = list.remove(); // remove first element
        System.out.println(s1 + " was removed");

        String s2 = list.removeFirst(); // remove first element
        System.out.println(s2 + " was removed");

        String s3 = list.removeLast(); // remove last element
        System.out.println(s3 + " was removed");

        //Queue/Deque poll methods
        String p1 = list.poll(); //remove first element
        System.out.println(p1 + " was remove");

        String p2 = list.pollFirst(); //remove first element
        System.out.println(p2 + " was remove");

        String p3 = list.pollLast(); //remove last element
        System.out.println(p3 + " was remove");

        list.push("Sydny");
        list.push("Brisnane");
        list.push("Canberra");
        System.out.println(list);

        String p4 = list.pop(); // remove first element
        System.out.println(p4 + " was removed");
    }

    private static void gettingElement(LinkedList<String> list){
        System.out.println("Retrieved Element: " + list.get(4));
        System.out.println("First Element: " + list.getFirst());
        System.out.println("First Element: " + list.getLast());

        System.out.println("Darwin is at position: " + list.indexOf("Darwin"));
        System.out.println("Melbourne is at position: " + list.lastIndexOf("Melbourne"));
        //Queue retrieval method
        System.out.println("Element from element(): " + list.element());
        //Stack retrieval methods
        System.out.println("Element from peek(): " + list.peek());
        System.out.println("Element from peekFirst(): " + list.peekFirst());
        System.out.println("Element from peekLast(): " + list.peekLast());
    }

    public static void printItinerary1(LinkedList<String> list){
        //for-loop
        System.out.println("Trip start at " + list.getFirst());
        for (int i = 1; i < list.size(); i++){
            System.out.println("--> From: " + list.get(i - 1) + " to " + list.get(i));
        }
        System.out.println("Trip end at " + list.getLast());

    }
    public static void printItinerary2(LinkedList<String> list){
        //for-each
        System.out.println("Trip start at " + list.getFirst());
        String previousTown = list.getFirst();
        for (String town: list){
            System.out.println("--> From: " + previousTown + " to " + town);
            previousTown = town;
        }
        System.out.println("Trip end at " + list.getLast());
    }

    public static void printItinerary3(LinkedList<String> list){
        //List-Iterator
        System.out.println("Trip start at " + list.getFirst());
        String previousTown = list.getFirst();

        ListIterator<String> iterator = list.listIterator(1);
        while (iterator.hasNext()){
            var town = iterator.next();
            System.out.println("--> From: " + previousTown + " to " + town);
            previousTown = town;
        }
        System.out.println("Trip end at " + list.getLast());
    }
    private static void testIterator(LinkedList<String> list){
        var iterator = list.listIterator();
        while(iterator.hasNext()){
//            System.out.println(iterator.next());
            if(iterator.next().equals("Brisbane")){
//                iterator.remove();
                iterator.add("Lake Wivenhoe");
            }
        }

        while (iterator.hasPrevious()){
            System.out.println(iterator.previous());
        }
        System.out.println(list);
        var iterator2 = list.listIterator(3);
        System.out.println(iterator2.previous());
    }
}
