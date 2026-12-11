package AutoBoxing_Unboxing.Project;

import java.util.ArrayList;
import java.util.Random;

public class Store {
    public static void main(String[]args){
        Bank bank = new Bank("aba");
        bank.addBranch("pp");
        bank.addCustomer("pp", "reiy", 20.34);
        bank.addCustomerTransaction("pp", "reiy", 1000);
        bank.addCustomerTransaction("pp", "reiy", 500000);
        bank.addCustomerTransaction("pp", "reiy", 700);
        bank.addCustomerTransaction("pp", "reiy", 50);
        bank.addCustomerTransaction("pp", "reiy", 20);
        bank.addCustomerTransaction("pp", "reiy", 10);
        Random rand = new Random(42); // fixed seed = reproducible results
        String[] branches = {"pp", "sr", "btb"};
        String[] names = {"dara", "sophea", "vannak", "sreyneang", "rithy",
                "chantha", "malis", "piseth", "kunthea", "bunthoeun"};

        for (String branch : branches) {
            bank.addBranch(branch);

            for (String name : names) {
                // starting balance between 500.00 and 5000.00
                double initial = 500 + rand.nextDouble() * 4500;
                initial = Math.round(initial * 100.0) / 100.0;
                bank.addCustomer(branch, name, initial);

                // 5 to 8 transactions per customer
                int txCount = 5 + rand.nextInt(4);
                for (int i = 0; i < txCount; i++) {
                    // alternate sign, so there's always a mix of + and -
                    double amount = 10 + rand.nextDouble() * 290; // 10 to 300
                    amount = Math.round(amount * 100.0) / 100.0;
                    if (i % 2 == 1) amount = -amount;

                    bank.addCustomerTransaction(branch, name, amount);
                }
            }
        }
        bank.listCustomer("pp", true);
        System.out.println("=".repeat(30));
        bank.listCustomer("sr", true);
        System.out.println("=".repeat(30));
        bank.listCustomer("btb", true);
    }
    public static class Bank{
        private String name;
        private ArrayList<Branch> branches = new ArrayList<>();

        public Bank(String name){
            this.name = name;
        }

        private Branch findBranch(String name){
            for (Branch b : branches){
                if (b.getName().equalsIgnoreCase(name)){
                    return b;
                }
            }
            return null;
        }
        public boolean addBranch(String name){
            if (findBranch(name) != null){
                return false;
            }
            branches.add(new Branch(name));
            return true;
        }
        public boolean addCustomer(String branchName, String customerName, double initializeDeposit){
            Branch branch = findBranch(branchName);
            if (branch == null){
                return false;
            }
            Customer customer = branch.findCustomer(customerName);
            if (customer != null){
                return false;
            }
            branch.newCustomer(customerName,initializeDeposit);
            return true;
        }
        public boolean addCustomerTransaction(String branchName, String customerName, double transactionAmount){
            Branch branch = findBranch(branchName);
            if (branch == null){
                return false;
            }
            Customer customer = branch.findCustomer(customerName);
            if (customer == null){
                return false;
            }
            customer.addTransaction(transactionAmount);
            return true;
        }
        public void listCustomer(String branchName, boolean printTransaction){
            Branch branch = findBranch(branchName);
            if (branch == null){
                System.out.println("branch not found");
                return ;
            }
            if (printTransaction){
                System.out.println("Branch " + branchName);
                for (Customer c : branch.customers){
                    System.out.println("-".repeat(30));
                    System.out.println("Customer Name: " + c.getName());
                    for (double d : c.transactions){
                        System.out.printf("Amount: $%5.2f (%s)%n", d, d>0 ? "credit" : "debit");
                    }
                }
            } else {
                System.out.println("Branch " + branchName);
                for (Customer c : branch.customers){
                    System.out.println("-".repeat(30));
                    System.out.println("Customer Name: " + c.getName());
                }
            }
        }
    }
    public static class Branch{
        private String name;
        private ArrayList<Customer> customers = new ArrayList<>();

        public Branch(String name){
            this.name = name;
        }
        private Customer findCustomer(String name){
            for (Customer c : customers){
                if (c.getName().equalsIgnoreCase(name)){
                    return c;
                }
            }
            return null;
        }
        public boolean newCustomer(String name, double initializeTransaction){
            if (findCustomer(name) != null){
                return false;
            }
            customers.add(new Customer(name, initializeTransaction));
            return true;
        }
        public boolean addCustomerTransaction(String name, double transactionAmount){
            Customer customerFound = findCustomer(name);
            if (customerFound == null){
                return false;
            }
            customerFound.addTransaction(transactionAmount);
            return true;
        }
        public String getName(){
            return name;
        }
        public ArrayList<Customer> getCustomers(){
            return customers;
        }
    }

    public static class Customer{
        private String name;
        private ArrayList<Double> transactions;

        public Customer(String name, double initializeTransaction){
            this.name = name;
            this.transactions = new ArrayList<>();
            transactions.add(initializeTransaction);
        }
        public String getName(){
            return name;
        }
        public ArrayList<Double> getTransactions(){
            return transactions;
        }
        public void addTransaction(double transactionAmount){
            transactions.add(transactionAmount);
        }
    }
}
