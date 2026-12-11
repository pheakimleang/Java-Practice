package Challenge;

import java.util.Arrays;
import java.util.Scanner;

public class FindAndRemoveDuplicateArrayValues {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter number to create array: ");
        int element = scanner.nextInt();
        int[] arrayElement = new int[element];

        for (int i = 0; i < arrayElement.length;i++){
            System.out.print("Index " + i + " value : " );
            int arrayValue = scanner.nextInt();
            arrayElement[i] = arrayValue;
        }
        int counter = 0;
        System.out.println("-".repeat(30));
        System.out.println("Original Array: " + Arrays.toString(arrayElement));
        System.out.print("enter number to remove: ");
        int indexToRemove = scanner.nextInt();

        int[] tempArray = arrayElement;
        for (int i = 0; i < tempArray.length; i++){
            if (tempArray[i] == indexToRemove){
                counter++;
            };
        }

        int[] newArray = new int[element - counter];
        for (int i = 0, j = 0; i < arrayElement.length; i++){
            if (arrayElement[i] == indexToRemove){
                continue;
            }
            newArray[j]= arrayElement[i];
            j++;
        }
        System.out.println("-".repeat(30));
        System.out.println("remaining array : " + Arrays.toString(newArray));
        System.out.print("removed count: ");
        System.out.println(counter > 0 ? counter : "not found!");
    }
}