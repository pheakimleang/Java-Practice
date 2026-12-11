package DataStructure_Algoritm_Mastery;

import java.util.Arrays;
import java.util.Random;

public class Bubble_Sort {
    static void main(String[] args) {
        int[] unsortedArray = getRandomArray(1000);

        int[] sortedArray = Arrays.copyOf(unsortedArray,unsortedArray.length);
        Arrays.sort(sortedArray);
        System.out.println(unsortedArray.length + " Unsort Array: " + Arrays.toString(unsortedArray));
        System.out.println(sortedArray.length + " Sorted Array AESC: " + Arrays.toString(sortedArray));
        System.out.println("-".repeat(30));

        int[] reverseSort = Arrays.copyOf(unsortedArray,unsortedArray.length);
        sortInterger(reverseSort);
    }
    public static int[] getRandomArray(int length){
        Random random= new Random();
        int[] newArray = new int[length];

        for (int i = 0; i < length; i++){
            newArray[i] = random.nextInt(10000);
        }
        return newArray;
    }

    public static int[] sortInterger(int[] array){
        int[] sortArray = Arrays.copyOf(array, array.length);
        int temp;
        boolean flag = true;
        while(flag){
         flag = false;
         for (int i = 0; i < sortArray.length - 1; i++){
             if (sortArray[i] < sortArray[i + 1]){
                 temp = sortArray[i];
                 sortArray[i] = sortArray[i + 1];
                 sortArray[i + 1] = temp;
                 flag = true;
                 System.out.println("----->" + Arrays.toString(sortArray));
             }
         }
        }
            System.out.println("->" + Arrays.toString(sortArray));
        return sortArray;
    }
}