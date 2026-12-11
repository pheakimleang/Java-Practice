package MasteringArray.Iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorHowToUse {
    public static void main(String[] args) {
        Object ArrayList;
        ArrayList<Food> allFood = new ArrayList<>();
        allFood.add(new Food("Snack", 20));
        allFood.add(new Food("Pepso", 10));
        allFood.add(new Food("Milk", 30));
        Iterator<Food> it = allFood.iterator();
        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());
    }
    public static class Food{
        private String name;
        private int price;
        public Food(String name, int price){
            this.name = name;
            this.price = price;
        }
        @Override
        public String toString(){
            return "Name: " + name + " Price: " + price;
        }
    }
}