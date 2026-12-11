package JavaStrongFoundation;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionErrorHandling {
    public static void main(String[]args) {
        int currentYear = 2026;
        try {
        System.out.println(inputFromScanner(currentYear));
        }catch (InputMismatchException e){
            System.out.println("Invalid input Try agains");
            System.out.println(inputFromScanner(currentYear));
        }

    }
    public static String inputFromScanner (int currentYear){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Hi, what's your name? ");
        String name = scanner.nextLine();
        System.out.println("Hi " + name + ", Thanks for taking the course :D");
        System.out.print("What year were you born? ");
        boolean validDOB = false;
        int age = 0;
        try{
            do {
                System.out.print("Enter a year of birth >= " + (currentYear - 125) + " and <= " + currentYear);
                String dateOFBirth = scanner.nextLine();
                age = currentYear - Integer.parseInt(dateOFBirth);
                validDOB = age < 0 ? false: true;
            } while (!validDOB);
        }catch(NumberFormatException e){
            System.out.println("Something went wrong try again...");
        }

        return "So you are " + age + " years old";
    }
    public static int checkDate ( int currentYear, String dateOfBirth){
        int dob = Integer.parseInt(dateOfBirth);
        int minimumYear = currentYear - 125;
        if ((dob < minimumYear) || (dob > currentYear)){
            return -1;
        }
        return currentYear - dob;
    }
}
