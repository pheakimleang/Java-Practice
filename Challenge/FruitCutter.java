package Challenge;

import java.util.Scanner;

public class FruitCutter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input your apple :");
        int apple = scanner.nextInt();
        System.out.print("Input your banana :");
        int banana = scanner.nextInt();
        System.out.print("Input your orange :");
        int orange = scanner.nextInt();
        fruitCutter(apple,banana,orange);
    }
    public static int fruitCutter(int apple, int banana, int orange){
        int result = apple + banana + orange;
        apple *= 2;
        banana *= 3;
        orange *= 4;
        System.out.println("here your fruit slice " + apple +" apples slice " + ", with " + banana + " bananas slice " + "with " + orange + " oranges slice");
        return result;
    };
    public static int juiceMaker(){
        int result = 0;
//how can i return 3 value from one method/function so i can past the value to another function
// instead of manually type to another method or ask for the input
        return result;
    };
}
