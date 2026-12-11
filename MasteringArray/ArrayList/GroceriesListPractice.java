package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class GroceriesListPractice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean flag = true;
        ArrayList<String> groceries = new ArrayList<>();
        while(flag){
            printAction();
            //compound expression
            switch (Integer.parseInt(scanner.nextLine())){
                case 1 -> addItems(groceries);
                case 2 -> removeItem(groceries);
                default -> flag = false;
            }
            groceries.sort(Comparator.naturalOrder());
            System.out.println("-".repeat(50));
            System.out.println(groceries);
            System.out.println("-".repeat(50));
        }
    }
    private static void addItems(ArrayList<String> grocerie){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Add item(s) [separate items by comma]: ");
        String[] items = scanner.nextLine().split(",");
//        grocerie.addAll(List.of(items));
        for (String i: items){
            String trimmed = i.trim();
            if (grocerie.indexOf(trimmed) < 0){
                grocerie.add(trimmed);
                System.out.println(grocerie.get(grocerie.indexOf(trimmed)) + " Added Successfully...");
            } else {
                System.out.println(grocerie.get(grocerie.indexOf(trimmed)) + " already exist ...");
            }
        }
    }
    private static void removeItem(ArrayList<String> grocerie){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Remove item(s) [separate items by comma]: ");
        String[] items = scanner.nextLine().split(",");
        for (String i: items){
            String trimmed = i.trim();
            System.out.println(grocerie.get(grocerie.indexOf(trimmed)) + " Removed Successfully...");
            grocerie.remove(trimmed);
        }
    }
    public static void printAction(){
        String textBlock = """
                0 - to shitdown
                1 - to add item(s) to list (comma delimited list)
                2 - to remove item(s) to list (comma delimited list)
                Enter a number for wihch action you want to do: """;
        System.out.print(textBlock + " ");
    }
}