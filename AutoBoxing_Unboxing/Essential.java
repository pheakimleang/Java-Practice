package AutoBoxing_Unboxing;

import java.util.ArrayList;
import java.util.Arrays;

public class Essential {
    public static void main (String[]args) {
        Integer boxedInt = Integer.valueOf(15); // preferred but unnecessary
//        Integer deprecatedBoxing = new Integer(15); // old version/ removed since JDK 9
        int unboxedInt = boxedInt.intValue(); // unnecessary

        // Automatic
        Integer autoboxed = 15;
        int autoUnboxed = autoboxed;
        System.out.println(autoboxed.getClass().getName());
        //autoUnboxed is become a primitive type now so it no loger
        //can use method
//        System.out.println(autoUnboxed.getClass().getName());

        //method return primitive type but JVM automatic Boxing it
        //bcuz it assign to (Double) Java.lang.Double class
        Double resultBoxed = getLiteralDoublePrimitive();

        //same happen to unboxing, method return Double object/wrapper
        //bcuz it assign to double primitive data type
        double resultUnboxed = getDoubleObject();

        System.out.println("-".repeat(30));
        //array of Iterger
        Integer[] wrapperArray = new Integer[5];
        wrapperArray[0] = 50;
        System.out.println(Arrays.toString(wrapperArray));
        //wrapper/object allow null while primitive not
        //try to printout it class and Name of index 0
        System.out.println(wrapperArray[0].getClass().getName());
        Character[] characterArray = {'a', 'b', 'c', 'd'};
        System.out.println(Arrays.toString(characterArray));

        var ourList = getList(1,2,3,4,5);
        System.out.println(ourList.getClass().getName());

    }
    // from 0 to many int value can be add
    // use for-loop to add int to ArrayList Integer
    private static ArrayList<Integer> getList(int... varargs){
        ArrayList<Integer> aList = new ArrayList<>();
        for (int i : varargs){
            aList.add(i);
        }
        return aList;
    }

    private static int returnAnInt(Integer i){
        return i;
    }

    private static Integer returnAnInteger(int i){
        return i;
    }

    private static Double getDoubleObject(){
        return Double.valueOf(100.00);
    }
    private static double getLiteralDoublePrimitive(){
        return 100.00;
    }
}
