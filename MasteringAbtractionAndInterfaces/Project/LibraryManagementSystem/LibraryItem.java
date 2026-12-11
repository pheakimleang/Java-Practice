package MasteringAbtractionAndInterfaces.Project.LibraryManagementSystem;

import java.util.ArrayList;

public abstract class LibraryItem {
    private String title;
    private int itemId;
    private boolean isAvailable = true;

    public LibraryItem(String title, int itemId){
        this.title = title;
        this.itemId = itemId;
    }

    public String getTitle(){
        return title;
    }

    public int getItemId(){
        return itemId;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setItemId(int itemId){
        this.itemId = itemId;
    }

    public boolean getIsAvailable(){
        return isAvailable;
    }

    public void setIsAvailable(boolean available){
        this.isAvailable = available;
    }

    public void displayInfo(){
        System.out.println(getClass().getName() + " not yet implement");
    };

    public abstract double calculateLateFee(int daysLate);

    public abstract String getItemType();


}
