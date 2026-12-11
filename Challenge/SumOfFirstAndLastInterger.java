package Challenge;

public class SumOfFirstAndLastInterger {
    static void main() {
        System.out.println(sumFirstAndLastDigit(202)); //4
        System.out.println(sumFirstAndLastDigit(-5)); //-1
        System.out.println(sumFirstAndLastDigit(5)); //10
        System.out.println(sumFirstAndLastDigit(154)); //5
        System.out.println(sumFirstAndLastDigit(19)); //10
        System.out.println(sumFirstAndLastDigit(10));
    }
public static int sumFirstAndLastDigit(int number){
    if (number < 0) return -1;
    if (number <= 9) return number + number;
    int lastDigit = number % 10;
    int firstDigit = 0;
    while (number >= 10) {
        number /= 10;
        firstDigit = number;
    }
    return firstDigit + lastDigit;
    }
}
