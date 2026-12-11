package MasteringArray;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArrayAndReverseCopy {
    static void main(String... args) {
        int[] array = readInterger();
        System.out.println(Arrays.toString(array));
        int[] arrayOne = Arrays.copyOf(array,array.length);


//        reverse(array);
//        System.out.println("final: " + Arrays.toString(array));
        int[] reversecopy = reverseCopy(array);
        System.out.println("after reverse: " + Arrays.toString(array));
        System.out.println("reverseCopy: " + Arrays.toString(reversecopy));


    }
    private static int findMin(int[] array){
        int min = Integer.MAX_VALUE;
        for (int el  : array){
            if (el < min){
                min = el;
            }
        }
        return min;
    }

    public static int[] readInterger(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a list of Interger: ");
        String string = scanner.nextLine();
        String[] split = string.split(",");
        int[] newArray = new int[split.length];
        for(int i = 0; i < split.length; i++){
            newArray[i] = Integer.parseInt(split[i].trim());
        }
        return newArray;
    }

    public static void reverse(int[] array){
        int maxIndex = array.length - 1;
        int halfArray = array.length / 2;
        for (int i = 0; i < halfArray; i++){
            int temp = array[i];
            array[i] = array[maxIndex - i];
            array[maxIndex - i] = temp;
            System.out.println("--> " + Arrays.toString(array));
        }
    }

    public static int[] reverseCopy(int[] array){
        int[] reverseCopy = Arrays.copyOf(array,array.length);
        int maxIndex = reverseCopy.length -1;
        for (int el : array){
            reverseCopy[maxIndex--] = el;
        }
        return reverseCopy;
    }


}
