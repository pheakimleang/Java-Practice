package Challenge;

public class ShareDigitBetweenTwoNumber {
    public static void main(String[]args) {
        System.out.println(hasSharedDigit(32, 23));
    }
    public static boolean hasSharedDigit (int num1, int num2){
        if (num1 < 10 || num1 > 99 || num2 < 10 || num2 > 99) return false;
        int firstTen = num1 / 10;
        int firstOne = num1 % 10;
        int secondTen = num2 / 10;
        int secondOne = num2 % 10;
        if (firstTen == secondTen || firstTen == secondOne ||  firstOne == secondTen || firstOne == secondOne) return true;
        return false;
    }
}

