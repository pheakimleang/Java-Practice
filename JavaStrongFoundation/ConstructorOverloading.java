package JavaStrongFoundation;

public class ConstructorOverloading {
    public static void main(String[]args) {
        Account reiy = new Account("123", 5000, "reiy", "reiy13@gmail.com", "010544911");
        reiy.printOut();
    }
    static class Account{
        private String number;
        private double balance;
        private String customerName;
        private String customerEmail;
        private String customerPhone;

        public Account(){
            this("12345", 2.50, "default name", "default address", "default phone");
            System.out.println("Emthy Constructor Called");
        }
        public Account(String number, double balance, String customerName, String customerEmail, String customerPhone){
            System.out.println("Account Constructor With Parameters Called");
            this.number = number;
            this.balance = balance;
            this.customerName = customerName;
            this.customerEmail = customerEmail;
            this.customerPhone = customerPhone;
        }
        public void printOut(){
            System.out.println("Number: " + number + "\n" +
                            "Balance: " + balance + "\n" +
                            "Name: " + customerName + "\n" +
                            "Email: " + customerEmail + "\n" +
                            "Phone: " + customerPhone + "\n"
                    );
        }
    }
}

