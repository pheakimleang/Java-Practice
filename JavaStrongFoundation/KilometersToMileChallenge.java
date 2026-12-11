package JavaStrongFoundation;

import java.util.Scanner;

public class KilometersToMileChallenge {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Kilometers/H to Miles/H :");
    double userInput = scanner.nextDouble();
    System.out.println(MilesPerHour(userInput));
    printConversion(userInput);

    }
    public static long MilesPerHour(double kilometersPerHour) {
        if (kilometersPerHour < 0) {
            return -1;
        }
        return Math.round(kilometersPerHour * 0.621371);
    }
    public static void printConversion(double kilometersPerHour){
        double milesPerHour = Math.round(kilometersPerHour * 0.621371);
        if (kilometersPerHour < 0){
            System.out.print("Invalid Value");
        } else {
            System.out.print(kilometersPerHour + " km/h = " + milesPerHour+" mi/h");
        }
    }
}
