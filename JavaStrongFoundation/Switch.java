package JavaStrongFoundation;

import java.util.Scanner;

public class Switch {
    public static void main(String[]args){
        int value = 1;
        if (value == 1){
            System.out.println("Value was 1");
        } else if (value == 2 ) {
            System.out.println("Value was 2");
        } else {
            System.out.println("Value not 1 or 2");
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("pick a day from 1 to 7: ");
        String dateInput1 = scanner.nextLine();
        System.out.println("you pick number: " + dateInput1 + ", which is: " + getQuarter(dateInput1));
// Enhanced JavaFundermental.Switch Statement
        int switchValue = 3;
        switch (switchValue) {
            case 1 -> System.out.println("Value was 1");
            case 2 -> System.out.println("Value was 2");
            case 3 -> System.out.println("Value was 3");
            default -> System.out.println("no value at all");
        }
    }
    public static String getQuarter(String month) {
        return switch (month) {
            case "m" -> "monday";
            case "t" -> "tuesday";
            case "w" -> "wednesday";
            case "tu" -> "thursday";
            case "f" -> "friday";
            case "s" -> "saturday";
            default -> "sunday";
        };
    }
}

