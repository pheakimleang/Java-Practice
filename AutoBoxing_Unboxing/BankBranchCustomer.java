package AutoBoxing_Unboxing;

import java.util.ArrayList;

public class BankBranchCustomer {
    public static void main(String[]args){
        Bank bank = new Bank("ABA");
        bank.addBranch("Penh");
        bank.addCustomer("penh", "reiy", 50.05);
        bank.addCustomer("penh", "nana", 175.34);
        bank.addCustomer("penh", "mean", 220.12);
        bank.addCustomerTransaction("penh", "rEiy", 44.22);
        bank.addCustomerTransaction("penh", "nanA", 12.44);
        bank.addCustomerTransaction("penh", "mEan", 1.65);

        bank.listCustomer("penH", true);
        bank.listCustomer("penH", false);

    }
    public static class Bank{
        private String name;
        private ArrayList<Branch> branches;

        public Bank (String name){
            this.name = name.toUpperCase();
            branches = new ArrayList<>();
        }

        private Branch findBranch (String name){
            for (Branch b : branches){
                if (b.getName().equalsIgnoreCase(name)){
                    return b;
                }
            }
            return null;
        }

        public boolean addBranch (String name){
            if (findBranch(name) == null){
                Branch branch = new Branch(name);
                branches.add(branch);
                return true;
            }
            return false;
        }
        //fixed
        public boolean addCustomer (String nameOfTheBranch, String nameOfThemCustomer, double initialTransaction){
            Branch branch = findBranch(nameOfTheBranch);
            if (branch == null){
                System.out.printf("Branch %s not exist...%n", nameOfTheBranch);
                return false;
            }
            Customer customerFound = branch.findCustomer(nameOfThemCustomer);
            if (customerFound != null){
                System.out.printf("Customer %s already exist in Branch %s%n", customerFound.getName(), branch.getName());
                return false;
            }
            branch.newCustomer(nameOfThemCustomer, initialTransaction);
            return true;
        }
        //fixed
        public boolean addCustomerTransaction (String nameOfTheBranch, String nameOfTheCustomer, double transaction){
            Branch branch = findBranch(nameOfTheBranch);
            if (branch == null){
                System.out.printf("Branch %s not exist...%n", nameOfTheBranch);
                return false;
            }
            Customer customerFound = branch.findCustomer(nameOfTheCustomer);
            if (customerFound == null){
                System.out.printf("Customer %s not exist in Branch %s%n", customerFound.getName(), branch.getName());
                return false;
            }
            branch.addCustomerTransaction(nameOfTheCustomer, transaction);
            return true;
        }
        //fixed
        public boolean listCustomer (String nameOfTheBranch, boolean printTransaction) {
            Branch branch = findBranch(nameOfTheBranch);
            if (branch == null) {
                return false;
            }
            int numberOrder = 0;
            if (printTransaction == true) {
                for (Customer c : branch.customers) {
                    ++numberOrder;
                    System.out.printf("[%d] Customer detail for %s:  (transaction print: %s)%n", numberOrder, c.getName(), "true");
                    for (double d : c.transactions) {
                        System.out.printf("Amount: $%10.2f (%s)%n", d, d < 0 ? "debit" : "credit");
                    }
                }
            }
            if (printTransaction == false) {
                for (Customer c : branch.customers) {
                    ++numberOrder;
                    System.out.printf("[%d] Customer detail for %s:  (transaction print: %s)%n", numberOrder, c.getName(), "false");
                }
            }
            return true;
        }
    }

    public static class Branch{
        private String name;
        private ArrayList<Customer> customers;

        public Branch(String name){
            this.name = name.toUpperCase();
            customers = new ArrayList<>();
        }

        private Customer findCustomer (String name){
            for (Customer c : customers){
                if (c.getName().equalsIgnoreCase(name)){
                    return c;
                }
            }
            return null;
        }

        //fixed
        public boolean newCustomer(String nameOfCustomer, double initialTransaction){
            if (findCustomer(nameOfCustomer) == null){
                var customer = new Customer(nameOfCustomer, initialTransaction);
                customers.add(customer);
                System.out.printf("Customer %s added successfully...%n", customer.getName());
                return true;
            }
            System.out.printf("Customer %s already exist...%n", name);
            return false;
        }

        public boolean addCustomerTransaction(String name, double transaction){
            if (findCustomer(name) == null){
                return false;
            }
            Customer customer = findCustomer(name);
            customer.transactions.add(transaction);
            return true;
        }

        public String getName(){
            return name;
        }

        public ArrayList<Customer> getCustomers() {
            return customers;
        }

    }

    public static class Customer{
        private String name;
        private ArrayList<Double> transactions;

        public Customer (String name, double initialize){
            this.name = name.toUpperCase();
            transactions = new ArrayList<>();
            transactions.add(initialize);
        }

        public ArrayList<Double> getTransactions() {
            return transactions;
        }

        public String getName() {
            return name;
        }

        public void addTransactions(double transaction){
            transactions.add(transaction);
        }
    }
}
