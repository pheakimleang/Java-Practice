package MySchool;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class RandomArrayValueWithNoDuplicateValue {
    static void main(String[] args) {
        int[] array = getRandomArray();
        System.out.println(Arrays.toString(array));
    }
    public static int[] getRandomArray(){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n: ");
        int length = scanner.nextInt();
        int[] newArray = new int[length];
        for (int i = 0; i < newArray.length; i++){
            newArray[i] = random.nextInt(1,length + 1);
            //min ≤ number < max
            //1 ≤ number < 11
            for (int j = 0; j < i; j++){
                if (newArray[j] == newArray[i]){
                    i--;
                    break;
                }
            }
        }
        return newArray;
    }
}