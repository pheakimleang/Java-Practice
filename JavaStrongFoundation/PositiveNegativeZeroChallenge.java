package JavaStrongFoundation;

import java.util.Scanner;

public class PositiveNegativeZeroChallenge {
    public static void main(String[]arge){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input Your Value: ");
        int userInput = scanner.nextInt();
        System.out.println("The Value Yout Input Is: " + userInput);
        checkNumber(userInput);
    }
    public static void checkNumber(int number){
        if (number > 0){
            System.out.print("Positive Value Type");
        } else if(number < 0){
            System.out.print("Negative Value Type");
        } else if(number == 0){
            System.out.print("Zero Value Type");
        }
    }
}
