package Challenge;

import java.util.Scanner;

public class FindGrade {
    public static void main(String[] arge) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("input your value type: ");
    int userInput = scanner.nextInt();
    System.out.print("the type of your value is: " + checkNumber(userInput));
    }
    //method that return String Value and accept parameter type int
    public static String checkNumber(int number) {
        String output;
        if (number > 0) {
            output = "positive";
        } else if (number < 0) {
            output = "negative";
        } else {
            output = "zero";
        }
        return output;
    }
    //practice
    public static String getGrade(int score){
        String grade;
        if (score >= 90 && score <= 100) grade = "A";
        else if (score >= 80 && score <= 89) grade = "B";
        else if (score >= 70 && score <= 79) grade = "C";
        else if (score >= 60 && score <= 69) grade = "D";
        else grade = "F";
        return grade;
    }
    //could be char
    public static char getGradeChar(int score){
        if (score >= 90 && score <= 100) return  'A';
        else if (score >= 80 && score <= 89) return 'B';
        else if (score >= 70 && score <= 79) return 'C';
        else if (score >= 60 && score <= 69) return 'D';
        else return 'F';
    }
}
