package JavaStrongFoundation;

import java.util.Scanner;

public class OopClass {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);
        Student student1 = new Student("Robert", 1, "IX Blue");
        Student student2 = new Student("Adam", 2, "IX Red");
        Student student3 = new Student("Julie", 3, "IX Blue");
        student1.printDetails();
        System.out.print("input your name: ");
        String name = scanner.nextLine();
        System.out.print("input your age: ");
        int age = scanner.nextInt();
        System.out.print("input your score: ");
        int score =  scanner.nextInt();
        char grade;
        if (score >= 90 && score <= 100) grade = 'A';
        else if (score >= 80 && score <= 89) grade = 'B';
        else if (score >= 70 && score <= 79) grade = 'C';
        else if (score >= 60 && score <= 69) grade = 'D';
        else grade = 'F';
        StudentResult studentResult01 = new StudentResult(name, age, score, grade);
        StudentResult studentResult02 = new StudentResult("Bun Sokunrathana", 19, score, 'A');
        studentResult01.output();
        studentResult02.output();
    }
    public static class Student{
        String name;
        int rollNo;
        String section;
        Student(String name, int rollNo, String section){
            this.name = name;
            this.rollNo = rollNo;
            this.section = section;
        }
        public void printDetails(){
            System.out.print("Student detail: ");
            System.out.println(this.name + ", " + this.rollNo + ", " + this.section);
        }
    }
    public static class StudentResult{
        String name;
        int age;
        int score;
        char grade;
        StudentResult(String name, int age, int score, char grade){
            this.name = name;
            this.age = age;
            this.score = score;
            this.grade = grade;
        }
        public void output(){
            System.out.println("Name: " + name + " Age: " + age + " Score: " + score + " Grade: " + grade);
        }
    }
}