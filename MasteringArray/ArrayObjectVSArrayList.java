package MasteringArray;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayObjectVSArrayList {
    public record Grocery(String name, String type, int count){
        public Grocery(String name){
            this(name, "DAILY", 1);
        }

        @Override
        public String toString(){
            return String.format("%d %s in %s", count, name, type.toUpperCase());
        }
    }
    public static void main (String[]haha){
        //Normal Array Object (anything can be add into it)
        System.out.println("Normal Object Array with no type:");
        Object[] arrayObject = new Object[4];
        arrayObject[0] = new Grocery("milk");
        arrayObject[1] = new Grocery("banana", "PRODUCE", 6);
        arrayObject[2] = "yogurt";
        arrayObject[3] = 100;
        System.out.println(Arrays.toString(arrayObject));
        //Array of Grocery Record (can only add Grocery item to it)
        System.out.println("Array with Grocery Record type:");
        Grocery[] groceryArray = new Grocery[3];
        groceryArray[0] = new Grocery("coffee");
        groceryArray[1] = new Grocery("tea-bag", "DAILY", 1);
        groceryArray[2] = new Grocery("yogurt");
        System.out.println(Arrays.toString(groceryArray));
        //Normal ArrayList with no type
        System.out.println("ArrayList with no type: ");
        ArrayList groceryList = new ArrayList();
        groceryList.add(new Grocery("orange"));
        groceryList.add(new Grocery("black-tea", "DAILY", 10));
        groceryList.add("This is a string");
        System.out.println(groceryList);
        //ArrayList with Grocery Record type
        System.out.println("ArrayList with Grocery Record type: ");
        ArrayList<Grocery> groceries = new ArrayList<>();
        Grocery apples = new Grocery("apples");
        groceries.add(apples);
        groceries.add(new Grocery("banana", "DAILY", 20));
        groceries.set(1, new Grocery("kiwi", "daily", 10));
        groceries.add(new Grocery("coco"));
        System.out.println(groceries.indexOf(apples));
        //remove by using index
//        groceries.remove(2);
        //remove by using method indexOf(variable of type Grocery)
//        groceries.remove(groceries.indexOf(apples));
        System.out.println(groceries);
        System.out.println(groceries.get(groceries.indexOf(apples)));
    }
}
