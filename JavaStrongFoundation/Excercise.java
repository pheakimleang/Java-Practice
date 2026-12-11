package JavaStrongFoundation;

import java.util.Scanner;
public class Excercise {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        do {
            System.out.print("Enter number = ");
            int number = scanner.nextInt();
            boolean newNumber = false;
            do {
                System.out.println();
                System.out.println("Show Menu");
                System.out.println("1. 1 + 3 + 5 + 7 + 9 + ... + 2n-1");
                System.out.println("2. 2 + 4 + 6 + 8 + 10 + ... + 2n");
                System.out.println("3. 1 - 2 + 3 - 4 + 5 + ... + n");
                System.out.println("4. 1/2 + 3/4 + 5/6 + 7/8 + ... + (2n-1)/2n");
                System.out.print("Choose Number : ");
                int choice = scanner.nextInt();
                System.out.println();
                switch (choice) {
                    case 1:
                        sumCase1(number);
                        break;
                    case 2:
                        sumCase2(number);
                        break;
                    case 3:
                        sumCase3(number);
                        break;
                    case 4:
                        sumCase4(number);
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }
                System.out.println();
                System.out.println("Sub menu");
                System.out.println("a. Choose number again");
                System.out.println("b. Enter number again");
                System.out.println("c. Exit");
                System.out.print("Choose sub menu : ");
                String sub = scanner.next();
                switch (sub) {
                    case "a":
                        break;
                    case "b":
                        newNumber = true;
                        break;
                    case "c":
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }
            } while (!newNumber && !exit);
        } while (!exit);
        System.out.println();
        System.out.println("Bart Rkun!");
        scanner.close();
    }

    static void sumCase1(int n) {
        int sum = 0;
        StringBuilder stringLiteral = new StringBuilder();
        int i = 1;
        do {
            int term = 2 * i - 1;
            sum += term;
            stringLiteral.append(term);
            if (i < n) stringLiteral.append(" + ");
            i++;
        } while (i <= n);
        System.out.println(stringLiteral + " = " + sum);
    }

    static void sumCase2(int n) {
        int sum = 0;
        StringBuilder stringLiteral = new StringBuilder();
        int i = 1;
        do {
            int term = 2 * i;
            sum += term;
            stringLiteral.append(term);
            if (i < n) stringLiteral.append(" + ");
            i++;
        } while (i <= n);
        System.out.println(stringLiteral + " = " + sum);
    }

    static void sumCase3(int n) {
        int sum = 0;
        StringBuilder stringLiteral = new StringBuilder();
        int i = 1;
        do {
            if (i % 2 == 1) {
                sum += i;
            } else {
                sum -= i;
            }
            if (i == 1) {
                stringLiteral.append(i);
            } else if (i % 2 == 1) {
                stringLiteral.append(" + ").append(i);
            } else {
                stringLiteral.append(" - ").append(i);
            }
            i++;
        } while (i <= n);
        System.out.println(stringLiteral + " = " + sum);
    }

    static void sumCase4(int n) {
        double sum = 0;
        StringBuilder stringLiteral = new StringBuilder();
        int i = 1;
        do {
            int odd = 2 * i - 1;
            int even = 2 * i;
            sum += (double) odd / even;
            stringLiteral.append(odd).append("/").append(even);
            if (i < n) stringLiteral.append(" + ");
            i++;
        } while (i <= n);
        System.out.printf("%s = %.5f%n", stringLiteral, sum);
    }
}
