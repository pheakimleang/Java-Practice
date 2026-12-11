package MasteringArray.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListBasic02 {
    public static void main(String[] arg){
        ArrayList<Integer> randomNumber = new ArrayList<>();
        randomNumber.add(25);
        randomNumber.add(10);
        randomNumber.add(5);
        System.out.println("Initial List: " + randomNumber);

        int firstE = randomNumber.get(0);
        System.out.println("First Element: " + firstE);

        randomNumber.set(1, 99);
        System.out.println("After Updated: " + randomNumber);

        randomNumber.remove(2);
        System.out.println("After Removal: " + randomNumber);

        Collections.sort(randomNumber);
        System.out.println("Looping Through Elements: ");
        for(int number : randomNumber){
            System.out.println(number + " ");
        }
    }
}
