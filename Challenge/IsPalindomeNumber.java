package Challenge;

public class IsPalindomeNumber {
    public static void main(String[]args) {
        System.out.println(isPalindrome(-1221));
    }
    public static boolean isPalindrome(int number){
        int originNumber = number;
        int reverse = 0;
        while (number != 0){
            int lastDigit = number % 10;
            reverse = reverse * 10 + lastDigit;
            number /= 10;
        }
        if (reverse != originNumber) return false;
        return true;
    }
}
