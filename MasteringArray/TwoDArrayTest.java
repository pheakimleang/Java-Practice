package MasteringArray;

import java.util.Arrays;

public class TwoDArrayTest {
    static void main(String[] args) {
        String[][] cars = new String[3][3];
        cars[0][0] = "Camero";
        cars[0][1] = "Carvette";
        cars[0][2] = "Silverado";
        cars[1][0] = "Mustang";
        cars[1][1] = "Ranger";
        cars[1][2] = "F-150";
        cars[2][0] = "Ferrari";
        cars[2][1] = "Lambo";
        cars[2][2] = "Tesla";

        String[][] cars2 =
                {{"Camero", "Carvette", "Silverado"},
                        {"Mustang", "Ranger", "F-150"},
                        {"Ferrari", "Lambo", "Tesla"}};

        for (String[] outerArray : cars) {
            System.out.println(Arrays.deepToString(outerArray));
        }
        System.out.println("-".repeat(30));

        for (int i = 0; i < cars.length; i++) {
            for (int j = 0; j < cars[i].length; j++) {
                System.out.print(cars[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("-".repeat(30));

        Object[] anyArray = new Object[3];

        anyArray[0] = new String[]{"hello", "hi", "gea", "wth", "urmom"};
        anyArray[1] = new int[][]{
                {10, 20, 30, 40},
                {50, 60, 70, 80},
                {90, 100}
        };
        anyArray[2] = new String[2][2][2];

        for (Object element : anyArray){
            System.out.println("Array type: " + element.getClass().getSimpleName());
            System.out.println("Array toString" + element);
            System.out.println(Arrays.deepToString((Object[]) element));
        }
    }
}