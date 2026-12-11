package JavaStrongFoundation;

public class forLoop {
    public static void main (String[]args){
        //for(initialization; Boolean_expression; update) {
        //   // Statements
        //}
        for (int i = 1; i <= 5 ; i++){
            System.out.println("loop " + i);
        }
        for (double rate = 2.0; rate <= 5.0; rate++){
            double interestAmout = calculateInterest(10000, rate);
            System.out.println("10000 at " + rate + "% interest = " + interestAmout);
        }
        for (double rate1 = 7.5; rate1 <= 10; rate1 += 0.25){
            double interestAmount1 = calcInterest(100,rate1);
//            if (interestAmount1 > 8.5){
//                break;
//            }
            System.out.println("100 at " + rate1 + "% interest = " + interestAmount1);
        }
        //
            int countOfMatch = 0;
            int sumOfmatch = 0;
            for (int i = 0; i <= 30; i++){
                if ((i % 3 == 0) && (i % 5 == 0)){
                    countOfMatch++;
                    sumOfmatch += i;
                    System.out.println("found a mathc = " + i);
                }
                //
            System.out.println("Sum = " + sumOfmatch);
            System.out.println("count = " + countOfMatch);
        }
    }
    public static double calculateInterest(double amount, double interestRate){
        return (amount *(interestRate / 100));
    }
    public static double calcInterest(double amount, double interestRate){
        return (amount * (interestRate / 100));
    }
}