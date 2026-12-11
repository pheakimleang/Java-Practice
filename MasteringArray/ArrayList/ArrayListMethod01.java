package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ArrayListMethod01 {
    static void main(String[] args) {
        String[] items = {"apples", "bananas", "milk", "eggs"};
        System.out.println("-".repeat(30));
        //using immutable List
        List<String> list = List.of(items);
        System.out.println(list);
        System.out.println("-".repeat(30));
//        list.add("yogurt");

        //
        ArrayList<String> groceries = new ArrayList<>(list);
        groceries.add("yogurt");
        System.out.println(groceries);
        System.out.println("-".repeat(30));

        ArrayList<String> nextList = new ArrayList<>(
                List.of("pickles", "mustard", "cheese")
        );
        System.out.println(nextList);
        System.out.println("-".repeat(30));

        groceries.addAll(nextList);
        System.out.println(groceries);
        //.get(); index 2 in the list
        System.out.println("Third Item: " + groceries.get(2));
        //.contains();
        if (groceries.contains("mustard")){
            System.out.println("List Contains mustard");
        }
        //.add()
        groceries.add("yogurt");
        //indexOf("String");
        System.out.println("first: " + groceries.indexOf("yogurt"));
        //lastIndexOf("String");
        System.out.println("last: " + groceries.lastIndexOf("yogurt"));
        //
        System.out.println("-".repeat(30));
        System.out.println(groceries);
        //.remove(index);
        groceries.remove(1);
        System.out.println(groceries);
        //.remove("String"); it wil remove the first one that match
        //if have duplicate
        groceries.remove("yogurt");
        System.out.println(groceries);
        //.removeAll(List.of("String",....));
        //it will remove all "apples" and "eggs" in the list
        groceries.removeAll(List.of("apples", "eggs"));
        System.out.println(groceries);
        //.retainAll(List.of("String",...));
        //remove everything except what is past into the
        //parameter
        groceries.retainAll(List.of("apples", "milk", "mustard", "cheese"));
        System.out.println(groceries);
        //.clear(); remove everything from the list
        groceries.clear();
        //.isEmpty() to check if it empty or not
        //return boolean value
        System.out.println("isEmpty: " + groceries.isEmpty());
        //
        groceries.addAll(List.of("apples", "milk", "mustard", "cheese"));
        groceries.addAll(Arrays.asList("eggs", "pickles", "mustard", "ham"));
        System.out.println(groceries);
        //.sort(Comparator.naturalOrder());
        //sort groceries list ASC
        groceries.sort(Comparator.naturalOrder());
        System.out.println(groceries);
        //sort groceries list DESC
        //.sort(Comparator.reverseOrder());
        groceries.sort(Comparator.reverseOrder());
        System.out.println(groceries);

        var groceryArray = groceries.toArray(new String[groceries.size()]);
        System.out.println(Arrays.toString(groceryArray));
    }
}