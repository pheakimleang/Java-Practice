package JavaStrongFoundation;

import java.util.Scanner;

public class OopInheritance {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("input your name: ");
        String name = scanner.nextLine();
        System.out.print("input your score: ");
        int score = scanner.nextInt();
        System.out.print("input yout rollNo: ");
        int rollNo = scanner.nextInt();
        System.out.print("what your section: ");
        String section = scanner.next() ;
        char grade;
        if (score >= 90 && score <= 100) grade = 'A';
        else if (score >= 80 && score <= 89) grade = 'B';
        else if (score >= 70 && score <= 79) grade = 'C';
        else if (score >= 60 && score <= 69) grade = 'D';
        else grade = 'F';
        Student student1 = new Student("phea kimleang", 'B', 02,"haha");
        Student student2 = new Student(name,grade,rollNo,section);
        student1.takeOut();
        student2.takeOut();
    }
    public static class Person{
        String name;
        Person(String name){
            this.name = name;
        }
    }
    public static class Student extends Person{
        int rollNo;
        String section;
        char grade;
        //initialize
        Student(String name,char grade, int rollNo, String section){
            super(name);
            this.grade = grade;
            this.rollNo = rollNo;
            this.section = section;
        }
        public void takeOut(){
            System.out.println("Name: " + name + " Grade: " + grade + " rollNo: " + rollNo + " Section: " + section);
        }
    }
}