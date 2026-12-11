package Person;

import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("S. Student");
            System.out.println("I. Intern");
            System.out.println("E. JavaFundermental.Employee");
            System.out.print("Enter Type Of Person: ");
            String type = scanner.nextLine();
            if ("Qq".contains(type)){
                System.out.println("Exit ...");
                break;
            }
            System.out.print("Enter Person Name: ");
            String name = scanner.nextLine();
            Person person = Person.initPerson(type,name);
            person.personInfo();
        }
    }
}

