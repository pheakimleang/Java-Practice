package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Testing000 {
    public record Groceries(String name, String type, int count){
        public Groceries(String name){
            this(name.toUpperCase(), "DAILY", 1);
        }
        @Override
        public String toString(){
            return String.format("%d %s in %s \n", count, name, type);
        }
        public static Groceries createItem(String name, String type, int count){
            return new Groceries(name.toUpperCase(),type,count);
        }
        public String getName(){
            return name;
        }
        public String getType(){
            return type;
        }
        public int getCount(){
            return count;
        }
    }
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Groceries> groceries = new ArrayList<>();
        boolean flag = true;
        int choice;
        while(flag){
            printAction();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch(choice){
                case 1 -> addItem(groceries);
                case 2 -> removeItem((groceries));
                default -> flag = false;
            }
            System.out.println("-".repeat(30));
            System.out.println("All Item: \n" + groceries);
        }
        System.out.println("Application Exiting...");
    }
    public static void addItem(ArrayList<Groceries> groceries){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter List Of Item to add [Seperate By Commas]: ");
        String[] arrayOfItem = scanner.nextLine().split(",");
        for (String item : arrayOfItem){
            String trimmed = item.trim();
            boolean found = false;
            for (Groceries grocery : groceries){
                if (grocery.name().equalsIgnoreCase(trimmed)){
                    found = true;
                    break;
                }
            }
            if (!found){
                groceries.add(new Groceries(trimmed));
                System.out.println(trimmed + " Added successfully...");
            } else {
                System.out.println(trimmed + " Already exist in the list...");
            }
        }
    }
    public static void removeItem(ArrayList<Groceries> groceries){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter List Of Item to remove [Seperate By Commas]: ");
        String[] arrayOfItem = scanner.nextLine().split(",");
        for (String item : arrayOfItem){
            boolean found = false;
            String eachItem = item.trim();
            for (int i = 0; i < groceries.size(); i++){
                if (groceries.get(i).name.equalsIgnoreCase(eachItem)){
                    System.out.println(item + " Removed successfully");
                    groceries.remove(i);
                    found = true;
                    break;
                }
            }
            if (!found){
                System.out.println(eachItem + " Not exist in the list...");
            }

        }
    }
    public static void printAction(){
        String textBlock = """
                1. Added Item
                2. Remove Item
                3. Exit
                """;
        System.out.print(textBlock + " ");
    }
}
