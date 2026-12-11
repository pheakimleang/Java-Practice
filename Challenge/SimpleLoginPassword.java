package Challenge;

import java.util.Scanner;

public class SimpleLoginPassword {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your password: ");
        int password = scanner.nextInt();
        while (true) {
            if (password == 1234){
                System.out.println("Login succesfully!");
                break;
            };
            System.out.println("wrong password try agains!");
            System.out.print("try again enter your password: ");
            password = scanner.nextInt();
        }
    }
}
