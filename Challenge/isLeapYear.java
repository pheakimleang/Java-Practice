package Challenge;

import java.util.Scanner;

public class isLeapYear {
    public static void main(String[] args) {
        System.out.print("input year: ");
        Scanner scanner = new Scanner(System.in);
        int inputYear = scanner.nextInt();
        System.out.println("is "+ inputYear + " a leap year: " + isLeapYear(inputYear));
    }
    public static boolean isLeapYear(int year){
        if (year < 1 || year > 9999){
            return false;
        }
        if (year % 4 ==0){
            if (year % 100 == 0){
                return year % 400 == 0;
            }
            return true;
        } else
            return false;
    }
}

