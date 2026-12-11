package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class ArrayListMethod00 {
    static void main(String[] args) {
        String[] items = {"apples", "bananas", "milk", "eggs"};
        //factory method of list   List.of();
        //A factory method is a design pattern where you create objects
        // through a dedicated method instead of calling a
        // constructor (new) directly.

        List<String> list = List.of(items); //using List.of() method
        //the list is now become immutable
        System.out.println(list);
        System.out.println(list.getClass().getName());
        System.out.println("-".repeat(25));
//        list.add("yogurt");

        //now it become mutable by using Array
        ArrayList<String> groceries = new ArrayList<>(list);
        groceries.add("yogurt");
        System.out.println(groceries);
        //can add a list of string like this
        ArrayList<String> nextList = new ArrayList<>(
                List.of("pickles", "mustard", "cheese")
        );
        nextList.add("coffee");
        System.out.println(nextList);
        //addAll method to add every in one go for ArrayList
        groceries.addAll(nextList);
        System.out.println(groceries);
    }
}