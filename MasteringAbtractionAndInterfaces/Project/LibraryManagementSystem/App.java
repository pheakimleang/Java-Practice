package MasteringAbtractionAndInterfaces.Project.LibraryManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<LibraryItem> CuteLibrary = new ArrayList<>();
        ArrayList<LibraryItem> CuteLibraryBorrowItem = new ArrayList<>();
        int choice;
        do {
            System.out.println("""
                    1. view library item
                    2. add library item
                    3. update library item
                    4. exit application
                    """);
            System.out.printf("enter your choice: ");
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: {
                    System.out.println("-".repeat(30));
                    for (LibraryItem eachItem : CuteLibrary) {
                        eachItem.displayInfo();
                    }
                    break;
                }
                case 2: {
                    printBookChoice();
                    int bookChoice = Integer.parseInt(scanner.nextLine());
                    switch (bookChoice) {
                        case 1: {
                            System.out.print("enter itemId: ");
                            int itemId = Integer.parseInt(scanner.nextLine());
                            System.out.print("enter author name: ");
                            String author = scanner.nextLine();
                            System.out.print("enter book title: ");
                            String title = scanner.nextLine();
                            CuteLibrary.add(new Book(itemId, author, title));
                            break;
                        }
                    }
                    break;
                }
                case 3: {
                    System.out.print("enter itemId: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("enter new title: ");
                    String title = scanner.nextLine();
                    updateItem(id,CuteLibrary,title);
                    break;
                }
                default: {
                    System.out.println("invalid input try again...");
                    break;
                }
            }
        } while (choice != 4);

    }
    public static void bookStuff(LibraryItem item){
        item.displayInfo();
        System.out.printf("Total: $%.2f %n", item.calculateLateFee(3));
    }
    public static void printBookChoice(){
        String textBlock = """
                1. Book
                2. Magazine
                """;
        System.out.print(textBlock + ": ");
    }
    public static void updateItem(int itemId, ArrayList<LibraryItem> items, String title){
        for(LibraryItem item : items){
            int id = item.getItemId();
            if (itemId == id){
                item.setTitle(title);
            }
        }
    }
}
