package MasteringArray;

import java.util.Arrays;

public class ArrayStartOf {
    public static void main(String[] args) {
        //normal way to create array
        int[] myIntArray = new int[10];
        myIntArray[5] = 50;

        double[] myDoubleArray = new double[10];
        myDoubleArray[2] = 3.5;

        String[] myStringArray = new String[10];
        myStringArray[3] = "helloworld";

        //initializer way to create array
        int[] firstFivePositive = new int[]{1,2,3,4,5,};

        //anonymous array
        String[] name = {"nana", "leang", "mean", "phea", "sean"};

        int[] firstTen = {1,2,3,4,5,6,7,8,9,10};
        System.out.println("first array value: " + firstTen[0]);
        //count length of array
        //array count from n - 1
        //if value is 10 it mean 10 -1 count from 0 to 9
        int arrayLength = firstTen.length;
        System.out.println("length of array is: " + arrayLength);
        System.out.println("last value of array is: " + firstTen[arrayLength - 1]);

        int[] newArray;
//        newArray = new int[]{5,4,3,2,1};
        //use loop to get all array
        newArray = new int[5];

        for (int i = 0; i < newArray.length; i++){
            newArray[i] = newArray.length - i;
        }

        for (int i = 0; i < newArray.length; i++){
            System.out.println("Array index" + i + " = " + newArray[i]);
        }
        //enhanced for-loop call for-each
        for (int allNew : newArray){
            System.out.println("enhanced for loop " + allNew);
        }
        //
        System.out.println();
//        System.out.println(newArray);
        System.out.println(Arrays.toString(newArray));

        Object objectVeriable = newArray;
        if (objectVeriable instanceof int[]){
            System.out.println("ObjectVeriable is really an int Array");
        }

        Object[] objectArray = new Object[3];
        objectArray[0] = "Hello";
        objectArray[1] = new StringBuilder("World");
        objectArray[2] = newArray;
    }
}
