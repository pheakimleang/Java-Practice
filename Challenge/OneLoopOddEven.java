package Challenge;

import java.util.Scanner;

public class OneLoopOddEven {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String input;
        do {
            System.out.print("Enter number : ");
            int number = Integer.parseInt(scanner.nextLine());

            String oddLine = "";
            String evenLine = "";
            int odd = 1;
            int sumOfOdd = 0;
            int even = 2;
            int sumOfEven = 0;

            for (int i = 1; i <= number; i++) {
                String addPlus = i > 1 ? " + " : "";
                oddLine  += addPlus + odd;
                evenLine += addPlus + even;
                sumOfOdd  += odd;
                sumOfEven += even;
                odd  += 2;
                even += 2;
            }
            System.out.println(oddLine  + " = " + sumOfOdd);
            System.out.println(evenLine + " = " + sumOfEven);
            System.out.print("Do you want to continue [Y/N] : ");
            input = scanner.nextLine();
        } while (input.equalsIgnoreCase("y"));

        System.out.println("Exit....");
        System.exit(0);
    }
}
