package MasteringArray;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class PraticeWithArray {
    static void main(String[] args) {
        int[] arrayOne = readInterger();
        System.out.println("-".repeat(30));
        System.out.println("Array Of String: " + Arrays.toString(arrayOne));
        System.out.println("-".repeat(30));

        int[] randomArray = getRandomArray(5);
        System.out.println("Random " + randomArray.length + " Array : " + Arrays.toString(randomArray));
        System.out.println("-".repeat(30));

        Arrays.sort(randomArray);
        System.out.println("Sorted Random Array: " + Arrays.toString(randomArray));
        System.out.println("-".repeat(30));

        int[] reverseSort = Arrays.copyOf(arrayOne,arrayOne.length);
        reverse(reverseSort);
        System.out.println("Swap Array In reverse: " + Arrays.toString(reverseSort));
        System.out.println("-".repeat(30));

        int[] bubbleSort = Arrays.copyOf(arrayOne,arrayOne.length);
        bubbleSort(bubbleSort);
        System.out.println("Bubble Sort DESC arrayOne Final Result: " + Arrays.toString(bubbleSort));

        bubbleSort(randomArray);
        System.out.println("Bubble Sort DESC RandomArray Final Result: " + Arrays.toString(randomArray));

    }
    public static int[] readInterger(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input List Of Array: ");
        String string = scanner.nextLine();
        String[] split = string.split(",");
        int[] newArray = new int[split.length];
        for(int i = 0; i < newArray.length; i++){
            newArray[i] = Integer.parseInt(split[i].trim());
        }
        return newArray;
    }

    public static void reverse(int[] array){
        int maxIndex = array.length - 1;
        int halfIndex = array.length / 2;
        for (int i = 0; i < halfIndex; i++){
            int temp = array[i];
            array[i] = array[maxIndex - i];
            array[maxIndex - i] = temp;
        }
    }

    public static int[] getRandomArray(int length){
        Random random = new Random();
        int[] newArray = new int[length];
        for (int i = 0; i < newArray.length; i++){
            newArray[i] = random.nextInt(1000);
        }
        return newArray;
    }

    public static int[] bubbleSort(int[] array){
        int[] newArray = Arrays.copyOf(array,array.length);
        int temp;
        boolean flag = true;
        while(flag){
            flag = false;
            for (int i = 0; i < newArray.length - 1; i++){
                if (newArray[i] < newArray[i + 1]){
                    temp = newArray[i];
                    newArray[i] = newArray[i + 1];
                    newArray[i + 1] = temp;
                    flag = true;
                }
                System.out.println("--->" + Arrays.toString(newArray));
            }
            System.out.println("->" + Arrays.toString(newArray));
        }
        return newArray;
    }
}
