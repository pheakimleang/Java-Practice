package MasteringArray;

import java.util.Arrays;

public class SwapArray {
    static void main(String[] args) {
        int[] arrayOne = {10,20,30,40,50};
        reverse(arrayOne);
    }
    private static void reverse(int[] array) {
        System.out.println("Array = " + Arrays.toString(array));
        int maxIndex = array.length - 1;
        int halfLength = array.length / 2;
        for (int i = 0; i < halfLength; i++) {
            int temp = array[i];
            array[i] = array[maxIndex - i];
            array[maxIndex - i] = temp;
        }
        System.out.println("Reversed array = " + Arrays.toString(array));
    }
}
