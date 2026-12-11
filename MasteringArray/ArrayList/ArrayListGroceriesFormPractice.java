package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListGroceriesFormPractice {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> groceries = new ArrayList<>();
        boolean flag = true;
        while (flag){
            printAction();
            int choice = scanner.nextInt();
            switch (choice){
                case 1 -> addItem(groceries);
                case 2 -> removeItem(groceries);
                default -> flag = false;
            }
            System.out.println(groceries);
        }
        System.out.println("Application Existing...");
    }
    public static void addItem(ArrayList<String> groceries){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Add List Of Item [Seperate by commas]: ");
        String[] items = scanner.nextLine().split(",");
        for (String i : items){
            String trimmed = i.trim();
            if (!groceries.contains(trimmed)){
                groceries.add(trimmed);
                System.out.println(groceries.get(groceries.indexOf(trimmed)) + " Added Successfully...");
            }
            else {
                System.out.println(groceries.get(groceries.indexOf(trimmed)) + " already exist...");
            }
        }
    }
    public static void removeItem(ArrayList<String> groceries){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Remove List Of Item [Seperate by commas]: ");
        String[] items = scanner.nextLine().split(",");
        for (String i : items){
            String trimmed = i.trim();
            if (groceries.contains(trimmed)){
                System.out.println(groceries.get(groceries.indexOf(trimmed)) + " Removed Successfully...");
                groceries.remove(groceries.indexOf(trimmed));
            }else {
                System.out.println(trimmed + " not exist...");
            }
        }
    }
    public static void printAction(){
        String textBlock = """
                0 - to shotdown
                1 - to add item(s) to list (comma delimited list)
                2 - to remove item(s) to list (comma delimited list)
                Enter a number for wihch action you want to do: """;
        System.out.print(textBlock + " ");
    }
}