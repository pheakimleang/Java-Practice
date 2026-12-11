package Challenge;

import java.util.Scanner;

public class CalcHourSalary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("input work hour: ");
        double workHour = scanner.nextDouble();
        double baseSalary = 0;
        double extraTime1 = (workHour - 100) * 1.25;
        double extraTime2 = (workHour - 120) * 1.50;
        double salaryDeduction = (100 - workHour) * 0.5;
        // base salary deductation check
        System.out.println("===============================");
        System.out.println("Total Hour: " + workHour+"H");
        if (workHour >= 100 && workHour > 1 && workHour <= 300){
            baseSalary = 50;
            System.out.println("Basic Salary: " + baseSalary+"$");
            if (workHour > 100 & workHour <= 120){
                double totalSalary;
                totalSalary = baseSalary + extraTime1;
                System.out.println("Total Salary: " + totalSalary+"$");
                System.out.println("--------------------------------");
                System.out.println("Bonus 1: " + extraTime1+"$");
            } else if (workHour > 120) {
                double totalSalary;
                totalSalary = baseSalary + extraTime1 + extraTime2;
                System.out.println("Total Salary: " + totalSalary+"$");
                System.out.println("--------------------------------");
                System.out.println("Bonus 1: " + extraTime1+"$");
                System.out.println("Bonus 2: " + extraTime2+"$");
            }
        } else if (workHour < 100 && workHour > 1) {
            baseSalary = 50 - salaryDeduction;
            System.out.println("Salary Deduction: -" + salaryDeduction+"$");
            System.out.println("Basic Salary: " + baseSalary+"$");
        } else{
            System.out.println("Invalid input");
            System.exit(1);
        }
        // overtime bonus check & total output
    }
}