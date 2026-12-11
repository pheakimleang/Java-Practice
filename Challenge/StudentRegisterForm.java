package Challenge;

import java.util.Scanner;

public class StudentRegisterForm {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("------- Student Register Form -------");
        System.out.print("Name: ");
        String studentName = scanner.nextLine();
        System.out.print("Gender M/F: ");
        String studentGender = scanner.nextLine();
        System.out.print("Score : ");
        int studentScore = scanner.nextInt();
        String grade = studentGrade(studentScore);
        System.out.println("Grade : " + grade);
        System.out.println("------- Subject -------");
        System.out.println("1. MIS (300$)");
        System.out.println("2. DESIGN (250$)");
        System.out.println("3. BIT (350$)");
        System.out.println("4. ASSOCIATE (200$)");
        System.out.print("Pick Your Subject : ");
        int choice = scanner.nextInt();
        failOrNot(grade,choice);
        String studentSubject = "";
        double basePrice = 0;
        switch (choice){
            case 1 -> {
                studentSubject = "MIS";
                basePrice = 300;
            }
            case 2 -> {
                studentSubject = "DESIGN";
                basePrice = 250;
            }
            case 3 -> {
                studentSubject = "BIT";
                basePrice = 350;
            }
            case 4 -> {
                studentSubject = "ASSOCIATE";
                basePrice = 200;
            }
        }
        int scholarshipDiscount = switch (grade) {
            case "A" -> 50;
            case "B" -> 30;
            case "C" -> 10;
            case "D" -> 5;
            default -> 0;
        };

        int discountScore = 0;
        if (studentScore >= 95)
            discountScore = 10;
        int discountGender ;
        if (studentGender.equals("f")) {
            discountGender = 5;
        } else discountGender = 0;
        //Calculate rate
        int adminFee ;
        int normalFee = 0;
        int labFee = 0;
        if (grade.equals("C") || grade.equals("D") || grade.equals("E") || grade.equals("F")){
            adminFee = 10;
        } else adminFee = 0;
        if (studentSubject.equals("ASSOCIATE")){
            labFee = 20;
        } else normalFee = 10;
        double afterScholarshipDiscount = basePrice - (basePrice * scholarshipDiscount / 100);
        double afterHighScoreDiscount = afterScholarshipDiscount - (afterScholarshipDiscount * discountScore /  100);
        double afterWomanDiscount = afterHighScoreDiscount - (afterHighScoreDiscount * discountGender / 100 );
        double afterNormalFee = afterWomanDiscount + normalFee;
        double afterAdminFee = afterNormalFee + adminFee;
        double afterLabFee = afterAdminFee + labFee;
        double finalPrice;
        finalPrice = afterLabFee;

        printResult(studentName,studentScore,studentGender,grade,studentSubject);
        printCalculateFinalResult(studentGender,grade,studentSubject,basePrice,scholarshipDiscount,afterScholarshipDiscount,discountScore,
                afterHighScoreDiscount,discountGender,afterWomanDiscount, normalFee,afterNormalFee,
                adminFee,afterAdminFee,labFee,afterLabFee,finalPrice);
    }
    public static String studentGrade (int score) {
        if (score >= 90 && score <= 100) return "A";
        else if (score >= 80 && score <= 89) return "B";
        else if (score >= 70 && score <= 79) return "C";
        else if (score >= 60 && score <= 69) return "D";
        else return "F";
    }
    public static void failOrNot(String grade,int subject){
        if (grade.equals("F") && (subject == 1 || subject == 2 || subject == 3)){
            System.out.println("========================================================");
            System.out.print("Grade F can only register Associate");
            System.exit(0);
        } else if ((!grade.equals("F")) && (subject == 4)){
            System.out.println("========================================================");
            System.out.println("Only Grade F can choose Associate");
            System.exit(0);
        }
    }
    public static void printResult(String name,int score,String gender,String grade,String Subject){
        System.out.println("========== Result ==========");
        System.out.println("name : " + name);
        System.out.println("Score : " + score);
        System.out.println("Gender : " + gender);
        System.out.println("Grade : " + grade);
        System.out.println("Subject : " + Subject);
    }
    public static void printCalculateFinalResult(String gender, String grade, String subject, double basePrice, double scholarshipDiscount,
                                                 double afterScholarshipDiscount, double discountScore, double afterHighScoreDiscount,
                                                 double discountGender, double afterWomanDiscount, double normalFee,
                                                 double afterNormalFee, double adminFee, double afterAdminFee,
                                                 double labFee, double afterLabFee, double finalPrice) {
        System.out.println("========== CALCULATION ==========");
        System.out.println("Base Price : " + basePrice + "$");
        System.out.println("Scholarship(" + scholarshipDiscount + "%) : $" + basePrice + " -> $" + afterScholarshipDiscount);
        if (grade.equals("A"))
            System.out.println("High Score(" + discountScore + "%) : $" + afterScholarshipDiscount + " -> $" + afterHighScoreDiscount);
        if (gender.equals("f"))
            System.out.println("Woman Discount(" + discountGender + "%) : $" + afterHighScoreDiscount + " -> $" + afterWomanDiscount);
        if (grade.equals("C") || grade.equals("D") || grade.equals("E") || grade.equals("F") && subject != "ASSOCIATE") {
            System.out.println("Normal Fee(" + normalFee + "$) : $" + afterWomanDiscount + " -> $" + afterNormalFee);
            System.out.println("Admin Fee(" + adminFee + "$) : $" + afterNormalFee + " -> $" + afterAdminFee);
        } else if (subject.equals("ASSOCIATE")){
            System.out.println("Admin Fee(" + adminFee + "$) : $" + afterNormalFee + " -> $" + afterAdminFee);
            System.out.println("Lab Fee(" + labFee + "$) : $" + afterAdminFee + " -> $" + afterLabFee);
        } else System.out.println("Normal Fee(" + normalFee + "$) : $" + afterWomanDiscount + " -> $" + afterNormalFee);
        System.out.println("========================================================");
        System.out.println("Final Price : $" + finalPrice);
    }
}
