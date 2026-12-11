package MasteringArray.Iterator;

import java.util.ArrayList;
import java.util.Scanner;

public class Iterator {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<BookStore> book = new ArrayList<>();
        String answer;
        do{
            System.out.print("Enter Book Title: ");
            String bookTitle = scanner.nextLine();
            System.out.print("Enter Book Genre: ");
            String bookGenre = scanner.nextLine();
            System.out.print("Enter Book Author: ");
            String bookAuthor = scanner.nextLine();
            System.out.print("Enter Book Price: ");
            double bookPrice = scanner.nextInt();
            book.add(new BookStore(bookTitle, bookGenre, bookAuthor, bookPrice));
            System.out.print("Contiued y or n?");
            scanner.nextLine();
            answer = scanner.nextLine();
        }while (!answer.equalsIgnoreCase("n"));
            System.out.println(book);
        //Iterator of BookStore Instance
        java.util.Iterator<BookStore> bookiterator = book.iterator();
        while (bookiterator.hasNext()){
            System.out.println(bookiterator.next());
        }
    }
    public static class BookStore{
        private String title;
        private String genre;
        private String author;
        private double price;
        public BookStore(String title, String genre, String author, double price){
            this.title = title;
            this.genre = genre;
            this.author = author;
            this.price = price;
        }
        public BookStore(String title, String genre){
            this(title, genre, "Unknow", 2.5);
        }
        @Override
        public String toString(){
            return "title: " + title + " genre: " + genre + " author: " + author + " price: " + getExtraPrice();
        }
        public String getTitle(){
            return title;
        }
        public String getGenre(){
            return title;
        }
        public String getAuthor(){
            return author;
        }
        public double getExtraPrice(){
            if (this.genre.equals("Romance")){
                return this.price += 5;
            } return price;
        }
        public void setTitle(String title){
            this.title = title;
        }
        public void setGenre(String genre){
            this.genre = genre;
        }
        public void setAuthor(String author){
            this.author = author;
        }
        public void setPrice(double price){
            this.price = price;
        }
    }
}