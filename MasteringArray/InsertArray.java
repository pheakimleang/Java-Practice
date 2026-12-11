package MasteringArray;

import java.util.Arrays;
import java.util.Scanner;

public class InsertArray {
    public static void main(String[] args) {
        int[] originalArray = editValue(createArray());
        System.out.println("-".repeat(30));
        System.out.println("Original Array: " + Arrays.toString(originalArray));
        int[] insertedArray = insertOneArray(originalArray);
        System.out.println("New Array: " + Arrays.toString(insertedArray));
    }
    public static int[] createArray(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int size = scanner.nextInt();
        int[] newArray = new int[size];
        return newArray;
    }
    public static int[] editValue(int[] array){
        Scanner scanner = new Scanner(System.in);
        int[] newArray = Arrays.copyOf(array,array.length);
        for (int i = 0; i < newArray.length; i++){
            System.out.print("Enter Element " + i + ": ");
            newArray[i] = scanner.nextInt();
        }
        return newArray;
    }
    public static int[] insertOneArray(int[] array){
        Scanner scanner = new Scanner(System.in);
        int[] newArray = new int[array.length + 1];
        int enteredIndex;
        do {
            System.out.print("Enter Index To Insert: ");
            enteredIndex = scanner.nextInt();
        }while (enteredIndex > array.length -1 || enteredIndex < 0);
        System.out.print("Insert Value: ");
        int value = scanner.nextInt();

//        for (int i = 0; i < enteredIndex; i++){
//            newArray[i] = array[i];
//        }
//        newArray[enteredIndex] = value;

        for (int i = 0; i < newArray.length; i++){
            if (i == enteredIndex){
                newArray[i] = value;
            } else if (i < enteredIndex) {
                newArray[i] = array[i];
            } else {
                newArray[i] = array[i - 1];
            }
        }

//        for (int i = newArray.length - 1; i > enteredIndex; i--){
//            newArray[i] = array[i - 1];
//        }
        System.out.println("-".repeat(30));
        System.out.println("Inserted Value: " + value + " at Index: " + enteredIndex + " Successfully.");
        return newArray;
    }
}