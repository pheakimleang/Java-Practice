package Challenge;

import java.util.Scanner;

public class KilobyteToMegabyte {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Convert kilobytes to Megabyte: ");
        int kiloBytes = scanner.nextInt();
        printMegaBytesAndKiloBytes(kiloBytes, scanner);
    }
    public static void printMegaBytesAndKiloBytes(int kiloBytes, Scanner scanner){
        double kbToMb = Math.round(kiloBytes * 0.001);
        double remainingOfKb = (kiloBytes * 0.001) % 1;
//        if(kiloBytes > 0){
//            System.out.println(kiloBytes + " Kb = " + kbToMb + "MB" + "and " + remainingOfKb);
//        } else{
//            System.out.println("Invalid Input Try Again!");
//            System.out.print("Enter a positive number: ");
//            kiloBytes = scanner.nextInt();
//        }
        while (kiloBytes <= 0){
          System.out.println("Invalid Input Try Again!");
            System.out.print("Enter a positive number: ");
            kiloBytes = scanner.nextInt();
        }
        System.out.println(kiloBytes + " Kb = " + kbToMb + "MB" + " and " + remainingOfKb);
    }
}

