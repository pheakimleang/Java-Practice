package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

record GroceryItem(String name, String type, int count){
    public GroceryItem(String name){
        this(name, "Dairy", 1);
    }
}

public class DefineArrayList {
    static void main(String[] args) {
        GroceryItem[] groceryArray = new GroceryItem[3];
        groceryArray[0] = new GroceryItem("milk");
        groceryArray[1] = new GroceryItem("apples", "PRODUCE", 6);
        groceryArray[2] = new GroceryItem ("oranges", "PRODUCE", 5);
        System.out.println(Arrays.toString(groceryArray));
        
        //create arrayList without define it type so
        //any type can be put in that array list
        //so we don't want that
        ArrayList objectList = new ArrayList();
        objectList.add(new GroceryItem("butter"));
        objectList.add("Yogurt");

        //by define type of ArrayList of GroceryItem record
        //a normal String "yogurt" can't be ad
        //only GroceryItem type are able to add
        ArrayList<GroceryItem> groceryItem = new ArrayList<>();
        groceryItem.add(new GroceryItem("coffee"));
//        groceryItem.add("yogurt");
    }

}