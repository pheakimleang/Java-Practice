package MySchool;

import java.util.Scanner;

public class CreateArrayAndRemoveByIndex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int number = scanner.nextInt();
        int[] array = new int[number];
        for (int i = 0; i <= number - 1; i++){
            System.out.print("index " + i + " = ");
            array[i] = scanner.nextInt();
        }

        StringBuilder originalArray = new StringBuilder("{");
        for (int i = 0; i < array.length; i++){
            originalArray.append(array[i]);
            if (i < array.length - 1){
                originalArray.append(", ");
            }
        }
        originalArray.append("}");

        System.out.println("Original Array: " + originalArray);

        int indexToRemove;
//        while(true) {
//            System.out.print("Enter Index to remove: ");
//            indexToRemove = scanner.nextInt();
//            if (indexToRemove >= 0 && indexToRemove <= array.length - 1){
//                break;
//            }
//        }

        do {
            System.out.print("Enter Index to remove: ");
            indexToRemove = scanner.nextInt();
        } while(indexToRemove > array.length - 1? (true) : (indexToRemove < 0) ? (true) : false);

        int removedValue = array[indexToRemove];
        int[] newArray = new int[array.length - 1];
        int j = 0;
        for (int i = 0; i < array.length; i++) {
            if (i != indexToRemove) {
                newArray[j] = array[i];
                j++;
            }
        }

        StringBuilder newArrayStr = new StringBuilder("{");
        for (int i = 0; i < newArray.length; i++) {
            newArrayStr.append(newArray[i]);
            if (i < newArray.length - 1) {
                newArrayStr.append(", ");
            }
        }
        newArrayStr.append("}");
        System.out.println("-".repeat(25));
        System.out.println("Removed Value: " + removedValue);
        System.out.println("New Array: " + newArrayStr);
    }
}
