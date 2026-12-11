package Polymorphism;

import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        while(true){
            Scanner scanner = new Scanner(System.in);
            System.out.println("A. Adventure");
            System.out.println("C. Comedy");
            System.out.println("S. SienceFiction");
            System.out.print("Enter Type Of Movie: ");
            String type = scanner.nextLine();
            if ("Qq".contains(type)){
                System.out.print("Exit ...");
                break;
            }
            System.out.print("Enter Movie Name: ");
            String movieName = scanner.nextLine();
            Movie theMovie = Movie.getMovie(type,movieName);
            theMovie.watchMovie();
        }
    }
}
