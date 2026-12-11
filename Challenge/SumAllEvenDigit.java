package Challenge;

public class SumAllEvenDigit {
    public static void main(String[]args) {
        System.out.println(getEvenDigitSum(12345678));
        System.out.println(getEvenDigitSum(252));
        System.out.println(getEvenDigitSum(-22));
        System.out.println(getEvenDigitSum(2000));
        System.out.println(getEvenDigitSum(20));
    }
    public static int getEvenDigitSum(int number){
        if (number < 0) return -1;
        int lastDigit = 0;
        int sumEvenDigit = 0;
        for (int i = number; i > 0 ; i /= 10){
            lastDigit = i % 10;
            if (lastDigit % 2 == 0){
                sumEvenDigit += lastDigit;
            }
        }
        return sumEvenDigit;
    }
}

