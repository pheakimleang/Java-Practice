package Bank;

import java.util.Random;

public class User {
    Random random = new Random();
    long min = 1_000_000_000_000_000L;
    long max = 9_999_999_999_999_999L;
    long number = min + (long)(random.nextDouble() * (max - min));

    private String username;
    private int userPassword;
    private String userEmail;
    private long userPhone;
    private long userID = number;
    private double balance;
    User(String username, int userPassword, String userEmail, long userPhone, double balance){
        this.username = username;
        this.userPassword = userPassword;
        this.userEmail = userEmail;
        this.userPhone = userPhone;
        this.balance = balance;
    }

    void printBank(){
        System.out.println(
                "Username: " + username + "\n" +
                "Password: " + userPassword + "\n" +
                "Email: " + userEmail + "\n" +
                "Phone: " + userPhone + "\n" +
                "userID: " + userID + "\n" +
                "Balance: " + balance + "\n"
        );
    }
    void witdraw (int amount){
        if (this.balance - amount < 0) {
            System.out.println("Insuffient amout your balance have only $" + this.balance + " left");
        } else if (amount <= 0) {
            System.out.println("Witdraw amount need to be positive!");
        } else {
            this.balance -= amount;
            System.out.println("You've witdraw $" + amount + " successfully, remaining balance = $" + this.balance);
        }
    }
    void fund (int amount){
        this.balance += amount;
        System.out.println("You've added $" + amount + " successfully, your account total = $" + this.balance);
    }
    public int getUserPassword() {
        return userPassword;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public long getUserPhone() {
        return userPhone;
    }

    public double getBalance() {
        return balance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setUserPhone(long userPhone) {
        this.userPhone = userPhone;
    }

    public void setUserPassword(int userPassword) {
        this.userPassword = userPassword;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public long getUserID() {
        return userID;
    }

    public void setUserID(long userID) {
        this.userID = userID;
    }
}
