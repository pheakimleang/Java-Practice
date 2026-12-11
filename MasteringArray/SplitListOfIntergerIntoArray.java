package MasteringArray;

import java.util.Arrays;
import java.util.Scanner;

public class SplitListOfIntergerIntoArray {
    static void main(String[] args) {
        int[] returnedArray = readInterger();
        System.out.println(Arrays.toString(returnedArray));

        int returnMin = findMin(returnedArray);
        System.out.println("min: " + returnMin);
    }
    public static int[] readInterger(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a list of interger: ");
        String input = scanner.nextLine();
        String[] split = input.split(",");
        int[] value = new int[split.length];
        for (int i = 0; i < split.length; i++){
            value[i] = Integer.parseInt(split[i].trim());
        }
        return value;
    }

    private static int findMin(int[] array){
        int min = Integer.MAX_VALUE;
        for (int element : array){
            if (element < min){
                min = element;
            }
        }
        return min;
    }
}