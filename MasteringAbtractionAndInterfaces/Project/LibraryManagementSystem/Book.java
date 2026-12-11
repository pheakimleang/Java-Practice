package MasteringAbtractionAndInterfaces.Project.LibraryManagementSystem;

import java.util.ArrayList;

public class Book extends LibraryItem implements Borrowable {
    private String author;

    public Book(int itemId, String author, String title){
        super(title, itemId);
        this.author = author;
    }

    @Override
    public void displayInfo(){
        String available = isAvailable() ? "Available" : "Not Available";
        System.out.printf("Id: %d Type: %s Author: %s Title: %s Status: %s %n", getItemId(),getItemType(),
                getAuthor(),getTitle(),available);
    };

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 1.00;
    }

    @Override
    public String getItemType() {
        return getClass().getSimpleName();
    }


    @Override
    public void borrowItem() {
        setIsAvailable(false);
    }

    @Override
    public void returnItem() {
        setIsAvailable(true);
    }

    @Override
    public boolean isAvailable() {
        return this.getIsAvailable();
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }

}
