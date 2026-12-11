package MySchool;

import java.util.Arrays;
import java.util.Scanner;

public class CheckDuplicateArrayValueForLoop {
    static void main(String[] args) {
        int[] array = enterArrayValue(InsertOneArray.createArray());
        System.out.println("-".repeat(30));
        System.out.println(Arrays.toString(array));

        int[] array1 = enterArrayValue(InsertOneArray.createArray());
        System.out.println(Arrays.toString(array1));
    }

//    For-Loop way
    public static int[] enterArrayValueFor(int[] array){
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < array.length; i++){
            System.out.print("Enter Value " + i + ": ");
            int value = scanner.nextInt();
            for (int j = 0; j < i ; j++){
                if (array[j] == value){
                    i--;
                    System.out.println("Duplicate Value! Try Again...");
                    break;
                }
            }
            array[i] = value;
        }
        return array;
    }

    //Recursion way
    private static int index = 0;
    public static int[] enterArrayValue(int[] array) {
        if (index == array.length) {
            index = 0;
            return array;
        };
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Value " + index + ": ");
        int value = scanner.nextInt();
        for (int j = 0; j < index; j++) {
            if (array[j] == value) {
                System.out.println("Duplicate Value! Try Again...");
                return enterArrayValue(array);
            }
        }
        array[index] = value;
        index++;
        return enterArrayValue(array);
    }
}
