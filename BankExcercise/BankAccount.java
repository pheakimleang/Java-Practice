package BankExcercise;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
public class BankAccount {
    Random random = new Random();
    static List<BankAccount> accounts = new ArrayList<>();
    long min = 1_000_000_000_000_000L;
    long max = 9_999_999_999_999_999L;
    long number = min + (long)(random.nextDouble() * (max - min));
    private String customerName;
    private int password;
    private String customerEmail;
    private String phoneNumber;
    private long accountNumber = number;
    private double balance;
    BankAccount(String customerName, int password, String customerEmail, String phoneNumber, double balance){
        setCustomerName(customerName);
        setPassword(password);
        setCustomerEmail(customerEmail);
        setPhoneNumber(phoneNumber);
        setBalance(balance);
    }
    void withdraw(int withdrawAmount){
        if (withdrawAmount < 0){
            System.out.println("withdraw amount need to be positive number!");
        } else if (this.balance - withdrawAmount <= 0) {
            System.out.println("Insufficient amount! you have $" + this.balance + " left" );
        } else {
            balance -= withdrawAmount;
            System.out.println("You withdraw $" + withdrawAmount + " remaining balance: $" + this.balance);
        }
    }
    void fund (int fundAmount){
        if (fundAmount < 0){
            System.out.println("Funding amount need to be positive amount");
        } else {
            this.balance += fundAmount;
            System.out.println("You've added $" + fundAmount + " to your account, total: $" + this.balance);
        }
    }
    void printBank(){
        System.out.println(
                "Name: " + customerName + "\n" +
                "Email: " + customerEmail + "\n" +
                "Phone: " + phoneNumber + "\n" +
                "Account ID: " + accountNumber + "\n" +
                "Balance: $" + balance + "\n"
        );
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    public int getPassword() {
        return password;
    }
}
