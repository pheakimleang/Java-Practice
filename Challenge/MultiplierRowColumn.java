package Challenge;

import java.util.Scanner;

public class MultiplierRowColumn {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        int userInput;
        do {
            System.out.print("input multiplier: ");
            userInput = scanner.nextInt();
        } while(userInput > 10 || userInput < 1);
        int choice;
        do {
            System.out.println("1. Row");
            System.out.println("2. Column");
            System.out.println("Select your table: ");
            choice = scanner.nextInt();
        }while (choice != 1 && choice !=2);
        if (choice == 1){
            while (userInput <= 10) {
                System.out.println("--- table:" + userInput);
                for (int i = 1; i <= 10; i++) {
                    System.out.println(userInput + " * " + i + " = " + (userInput * i));
                }
                userInput++;
            }
        }else {
            for (int i = 1; i <= 10; i++) {
                for (int col = userInput; col <= 10; col++) {
                    System.out.print(col + " * " + i + " = " + (col * i) + " | ");
                }
                System.out.println();
            }
        }
    }
    //test system.console
    public static int choice (){
        System.out.println("1. Row");
        System.out.println("2. Column");
        int input = Integer.parseInt(System.console().readLine("Select your table: "));
        return input;
    }
    static Scanner scanner = new Scanner(System.in);
    public static int choice1() {
        System.out.println("1. Row");
        System.out.println("2. Column");
        System.out.print("Select your table: ");
        return scanner.nextInt();
    }
}
