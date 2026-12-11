package Challenge;

public class ReverseInterger {
    public static void main(String[]args) {
        System.out.println(isPalindrome(-1221)); // true
        System.out.println(isPalindrome(707));   // true
        System.out.println(isPalindrome(11212)); // false
        System.out.println(isPalindrome(121));   // true
        System.out.println(isPalindrome(123));   // false
        outputLastDigit(1234567);
        removeLastDigit(1234567);
        System.out.println("-================================");
        reverseDigit(1234567);
    }
    public static boolean isPalindrome(int number){
        int originalNumber = number;
        int reverse = 0;
        while ( number != 0){
            int lastDigit = number % 10;
            reverse = reverse * 10 + lastDigit;
            number /= 10;
        }
        return originalNumber == reverse;
    }
    public static int outputLastDigit(int number){
        int lastDigit = number % 10;
        System.out.println("Last digit of " + number + " is : " + lastDigit);
        return lastDigit;
    }
    public static void removeLastDigit (int number){
        int originnumber = number;
        while (number != 0) {
            int removeLastDigit = number / 10;
            System.out.println("Last Digit of " + number + " removed result : " + removeLastDigit);
            number = removeLastDigit;
        }
    }
    public static void reverseDigit (int number){
        int originNumber = number;
        int reverse = 0;
        while (number != 0){
            int lastDigit = outputLastDigit(number);
            reverse = reverse * 10 + lastDigit;
            System.out.println("origin number " + originNumber + " is: " + reverse);
            number /= 10;}
    }
}
