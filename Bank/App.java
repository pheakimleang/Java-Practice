package Bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    static <BankAccount> void main() {
        Scanner scanner = new Scanner(System.in);
        Auth filePath = new Auth();
        List<BankAccount> accounts = new ArrayList<>();
        System.out.println("----- Welcome to our bank -----");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exist");
        int choice;
        do{
            System.out.println("please enter your choice");
            choice = scanner.nextInt();
        }while(choice != 1 && choice != 2 && choice != 3);
        switch (choice){
            case 1:{

            }
            case 2:{
                System.out.println("----- Register new account -----");
                System.out.print("Enter your name: ");
                String username = scanner.next();
                System.out.print("Setup your password: ");
                int userPassword = scanner.nextInt();
                System.out.print("Enter your email: ");
                String userEmail = scanner.next();
                System.out.print("Enter your phone number: ");
                long userPhone = scanner.nextLong();
                System.out.print("Input your balance: ");
                double userBalance = scanner.nextDouble();
            }
            case 3:{
                System.out.println("Existing...");
                System.exit(1);
            }
        }
    }
}
