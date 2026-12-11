package AutoBoxing_Unboxing;

import java.util.ArrayList;

public class Bank2 {
    public static void main(String[]haha){
//        CustomerClass reiy = new CustomerClass("Phea Kimleang", 10000);
        Bank ABA = new Bank("ABA Bank");
        ABA.addNewCustomer("Phea Kimleang", 100);
        ABA.addNewCustomer("Phea Kimmean", 500000);
        ABA.addNewCustomer("Bun Sokunratana", 500000);
        ABA.addNewCustomer("Sorm Uksophea", 500000);
        ABA.addNewCustomer("Bun Kimsean", 500000);

        ABA.addTransaction("Phea Kimleang", 100);
        ABA.addTransaction("Phea Kimleang", 100);
        ABA.addTransaction("Phea Kimleang", -200);
        ABA.addTransaction("Phea Kimleang", -200);
        ABA.addTransaction("Phea Kimleang", 1000);
        ABA.printStatement("phea kimleang");
        ABA.printCustomerDetail("phea kimleang");
    }
    public static class Bank{
        private String name;
        private ArrayList<CustomerClass> customers = new ArrayList<>();

        public Bank (String name){
            this.name = name;
        }

        private CustomerClass getCustomer(String customerName){
            for (CustomerClass c : customers){
                if (c.getName().equalsIgnoreCase(customerName)){
                    return c;
                }
            }
            return null;
        }

        public void addNewCustomer(String customerName, double initialDeposit){
            if (getCustomer(customerName) == null){
                CustomerClass customer = new CustomerClass(customerName, initialDeposit);
                customers.add(customer);
                System.out.printf("Customer %s added successfully...%n", customer.getName());
                return;
            }
            System.out.printf("%s already exist in the list...%n", customerName);
        }

        public void addTransaction(String customerName, double transactionAmount){
            CustomerClass customer = getCustomer(customerName);
            if (customer != null){
                customer.transactions.add(transactionAmount);
                System.out.printf("$%10.2f added successfully to %s%n", transactionAmount,customer.getName());
            }
        }

        private void printCustomerDetail(String name){
            var customer = getCustomer(name);
            if (customer != null){
                double total = 0;
                for (double all : customer.getTransactions()){
                    total += all;
                }
                System.out.printf("Customer: %s" +
                        "Total: $%2.2f(%s)", customer.getName(), total,total < 0? "debit" : "credit");

            }
        }

        public void printStatement(String name){
            var customer = getCustomer(name);
            if (customer == null){
                return;
            }
            System.out.println("-".repeat(30));
            System.out.println("Customer Name: " + customer.name);
            System.out.println("Transaction: ");
            for (double d : customer.transactions ){
                System.out.printf("$%10.2f (%s)%n", d, d < 0 ? "debit" : "credit");
            }
        }
    }

    //Customer record
    public record CustomerRecord(String name, ArrayList<Double> transactions){
        public CustomerRecord(String name, double initialDeposit){
            this(name.toUpperCase(), new ArrayList<>(500));
            transactions.add(initialDeposit);
        }
    }

    public static class CustomerClass{
        private String name;
        private ArrayList<Double> transactions;

        public CustomerClass(String name, double initialDeposit){
            this.name = name.toUpperCase();
            this.transactions = new ArrayList<>(500);
            transactions.add(initialDeposit);
        }

        public String getName(){
            return name;
        }
        public ArrayList<Double> getTransactions(){
            return transactions;
        }

        @Override
        public String toString() {
            return "CustomerClass{" +
                    "name='" + name + '\'' +
                    ", transactions=" + transactions +
                    '}';
        }
    }
}