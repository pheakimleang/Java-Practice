package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListBasic01 {
    public static void main(String[] args) {
        ArrayList<Double> list = new ArrayList<>();
        list.add(3.14);
        list.add(1.99);
        list.add(2.01);
        //<> this is call the Diamond operator
        ArrayList<String> fruit = new ArrayList<>();

        //add element
        fruit.add("Apple");
        fruit.add("Banana");
        fruit.add("Kiwi");
        fruit.add("Coconut");
        //add element by index
        fruit.add(1, "Berry");
        fruit.add("Wiwi");
        //remove element by index
        fruit.remove(3);
        //change element by index
        fruit.set(0, "Pineapple");
        //to sort arrayList
        Collections.sort(fruit);

        System.out.println(list);
        System.out.println(fruit);
        System.out.println(fruit.get(3));
        System.out.println(fruit.get(1));
        System.out.println(fruit.get(2));
        System.out.println(fruit.get(0));
        //
        System.out.println(fruit.size());

        int fruitSize = fruit.size();
        System.out.println(fruit);

        for (String fruitAll : fruit){
            System.out.println(fruitAll);
        }
    }
}