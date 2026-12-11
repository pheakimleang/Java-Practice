package JavaStrongFoundation;

public class Casting {
    public static void main(String[] args) {
        System.out.println("Are A and B Equal: " + areEqualByThreeDecimalPlaces(-3.1756,-3.175));
        System.out.println("---------------------");
        //JavaFundermental.Casting means forcing a value from one type into another type.
        //The syntax is always:
        //    (targetType) value
        //in js is Math.trunc()
        double num1 = 1.705;
        double num2 = 1.707;
        int num01 = (int) (num1 * 10);
        int num02 = (int) (num2 * 10);
        System.out.println(num01);
        System.out.println(num02);
        //testing
        double a = 1.5678;
        double b = 1.56232432;
        int c = (int) (a * 100);
        int d = (int) (b * 100);
        System.out.println(c);
        System.out.println(d);
        if (c == d){
            System.out.println(true);
        }
    }
    public static boolean areEqualByThreeDecimalPlaces(double a, double b) {
        long first = (long) (a * 1000);
        long second = (long) (b * 1000);
        return first == second;
    };
}

