package MasteringAbtractionAndInterfaces.Project.LibraryManagementSystem;

public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    public Magazine (String title, int itemId, int issueNumber){
        super(title, itemId);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayInfo(){
        String available = isAvailable() ? "Available" : "Not Available";
        System.out.printf("Id: %d Type: %s IssueNumber: %d Title: %s Status: %s %n", getItemId(),getItemType(),
                getIssueNumber(),getTitle(),available);
    };

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 0.50;
    }

    @Override
    public String getItemType() {
        return getClass().getSimpleName();
    }

    @Override
    public void borrowItem() {
        this.setIsAvailable(false);
    }

    @Override
    public void returnItem() {
        this.setIsAvailable(true);
    }

    @Override
    public boolean isAvailable() {
        return this.getIsAvailable();
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber){
        this.issueNumber = issueNumber;
    }
}
