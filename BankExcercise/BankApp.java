package BankExcercise;
public class BankApp {
    public static void main (String[]args){
        UserAccount joyAccount = new UserAccount();
        joyAccount.withdrawalAmount(100.0);
        joyAccount.depositFunds(250);
        joyAccount.withdrawalAmount(50);
        joyAccount.withdrawalAmount(200);

        joyAccount.depositFunds(100);
        joyAccount.withdrawalAmount(45.55);
        joyAccount.withdrawalAmount(54.46);

        joyAccount.withdrawalAmount(54.45);
    }
}
