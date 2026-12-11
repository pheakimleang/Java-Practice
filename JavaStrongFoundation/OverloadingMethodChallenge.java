package JavaStrongFoundation;

public class OverloadingMethodChallenge {
    public static void main(String[] args) {
        System.out.println("68in = " + convertToCentimeter(68)+ "cm");
        System.out.println("5ft, 8in = " + convertToCentimeter(5,8) + "cm");
    }
    public static double convertToCentimeter(int heightInInches){
        return heightInInches * 2.54;
    }
    public static double convertToCentimeter(int feet, int inches){
//        return ((feet * 12) + inches) * 2.54; can also do this
        return convertToCentimeter((feet * 12) + inches);// using method overloading
//        this is step by step of how it work more redable
//        int feetToInches = feet * 12;
//        int totalInches = feetToInches + inches;
//        double result = convertToCentimeter(totalInches);
//        return result;
    }
}
//1 inch = 2.54cm
//1 feet = 12 inches