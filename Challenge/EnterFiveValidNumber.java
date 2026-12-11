package Challenge;

import java.util.Scanner;

public class EnterFiveValidNumber {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        int numberX = 0;
        boolean validNumber = false;
        for (int i = 1; i <= 5; i++){
            do {
                System.out.print("enter number #X: ");
                numberX = scanner.nextInt();
                validNumber = numberX > 0 && numberX <= 5 ? true:false;
            }while (!validNumber);
            System.out.println("Entered number #" + numberX);
        }
        System.out.println("you have enter all 5 valid numeric number :D");
    }
}
