package MasteringArray;

import java.util.Arrays;
import java.util.Random;

public class ArrayBuildInMethod {
    public static void main(String[] args) {

        //print out 10 random array
        int[] firstArray = getRandomArray(10);
        System.out.println(Arrays.toString(firstArray));
        System.out.println("-".repeat(30));

        //use #method Arrays.sort(arrayValues); to sort from low to high
        Arrays.sort(firstArray);
        System.out.println(Arrays.toString(firstArray));
        System.out.println("-".repeat(30));

        //create new array with unassign value
        int[] secondArray = new int[10];
        System.out.println(Arrays.toString(secondArray));
        System.out.println("-".repeat(30));

        //use #method fill() to assign it all emthy array to value of 5
        Arrays.fill(secondArray, 5);
        System.out.println(Arrays.toString(secondArray));
        System.out.println("-".repeat(30));

        //create 10 random array[]
        int[] thirdArray = getRandomArray(10);
        System.out.println(Arrays.toString(thirdArray));
        System.out.println("-".repeat(30));

        //use method #copyOf(orinal array, int newLenght) to copy array
        int[] forthArray = Arrays.copyOf(thirdArray, thirdArray.length);
        System.out.println(Arrays.toString(forthArray));
        System.out.println("-".repeat(30));

        //testing create 10 random arrays
        int[] fifthArray = getRandomArray(10);
        System.out.println("original fifthArrays: " + Arrays.toString(fifthArray));

        //let's copy only first 5 length of fifthArray, and sort it aswell
        int[] sixthArray = Arrays.copyOf(fifthArray,5);
        Arrays.sort(sixthArray);
        System.out.println("5 copy of fifthArrays & sort: " + Arrays.toString(sixthArray));

        //let's copy fifthArray instead of 10 i make it length 15
        //sort it too
        int[] seventhArray = Arrays.copyOf(fifthArray, 15);
        Arrays.sort(seventhArray);
        System.out.println("15 copy of 10 fifthArray: " + Arrays.toString(seventhArray));
        System.out.println("-".repeat(30));

    }
    private static int[] getRandomArray(int length){
        Random random = new Random();
        int[] newInt = new int[length];
        for (int i = 1; i < length; i++){
            newInt[i] = random.nextInt(100);
        }
        return newInt;
    }
}
