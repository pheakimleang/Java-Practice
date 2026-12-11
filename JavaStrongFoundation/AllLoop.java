package JavaStrongFoundation;

import java.util.Scanner;
public class AllLoop {
    public static void main(String[]args){
        //for-loop
        for (int i = 0; i <=5; i++){
            System.out.println("for loop" + i);
        }
        //for-each
        int[] arrNumber = {10,20,30,40,50};
        for (int allNumb: arrNumber){
            System.out.println("this is: " + allNumb);
        }
        //while loop
        int x = 10;
        while (x < 20){
            x++;
            System.out.println("this is x" + x);
        }
        //do-while
        Scanner scanner = new Scanner(System.in);
        String username;
        do {
            System.out.print("enter your username: ");
            username = scanner.nextLine();
        } while (!username.equals("reiy"));
        System.out.println("--- greeting: " + username);
        //break used to exit a loop immediately
        int num = 5;
        while (num < 20){
            if (num == 10) break;
            System.out.println("value of num: " + num);
            num++;
        }
        // Contiue skip the current
        //iteration and jump to the next one
        int num2 = 2;
        while (num2 < 10){
            num2++;
            if (num2 % 2 == 1) continue;
            System.out.println("value of num2:  " + num2);
        }
    }
}
//for-loop
//for(initialization; Boolean_expression; update) {
//        // Statements
//        }
// used to execute a block of code a specific number of times.
//It is particularly useful when the number of iterations is known beforehand

//for-each
//for(declaration : expression) {
//        // Statements
//        }
//is useful even when you do not know
// how many times a task is to be repeated.

//while-loop
//while(Boolean_expression) {
//        // Statements
//        }
//repeatedly executes a code block as long as a given condition is true.
//
// The while loop is an entry control loop,
//where conditions are checked before executing the loop's body.

//do-while
//do {
//   // Statements
//}while(Boolean_expression);
//
//do while loop is guaranteed to execute at least one time.
// The do-while loop is an exit control loop where the condition is checked
//after executing the loop's body.

//
//int number = 0;
//        while(number < 15){
//number++;
//        if (number <= 5){
//        System.out.println("Skipping number: " + number);
//                continue;
//                        }
//                        System.out.println("Number: " + number);
//            if(number >= 15){
//        System.out.println("Breaking at: " + number);
//                break;
//                        }
//                        }


//    public static int sumDigits(int number){
//        if (number < 0) {return -1;}
//        int sum = 0;
//        while (number > 9){
//            sum +=(number % 10);
//            number = number / 10;
//        }
//        sum += number;
//        return sum;
//    };
