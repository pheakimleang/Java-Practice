package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class MoreLists {
    static void main(String[] args) {
        String[] item = {"apple", "bananas", "milk", "eggs"};

        List<String> list = List.of(item);
        System.out.println(list);
        System.out.println(list.getClass().getName());
//        list.add("Yogurt");
        ArrayList<String> grocerie = new ArrayList<>(list);
        grocerie.add("yogurt");
        System.out.println(grocerie);

        ArrayList<String> nextList = new ArrayList<>(List.of("pickles", "mustard", "cheese"));
        System.out.println(nextList);

        grocerie.addAll(nextList);
        System.out.println(grocerie);
    }
}
