package MySchool;

import java.util.Arrays;
import java.util.Scanner;

public class CheckDuplicateArrayValueRecursion {
    static void main(String[] args) {
        System.out.println(Arrays.toString(enterValue(InsertOneArray.createArray())));
        System.out.println(Arrays.toString(enterValue(InsertOneArray.createArray())));
    }
    public static int index = 0;
    public static int[] enterValue(int[] array){
        Scanner scanner = new Scanner(System.in);
      if (index == array.length){
          index = 0;
          return array;
      }
        System.out.print("Enter Value Of Index " + index + ": ");
        int value = scanner.nextInt();
        for (int j = 0; j < index; j++){
            if (array[j] == value){
                System.out.println("Duplicate Value...");
                return enterValue(array);
            }
        }
        array[index] = value;
        index++;
        return enterValue(array);
    };
}
