package AutoBoxing_Unboxing;
import java.util.ArrayList;

public class SimpleBankApp {
    public record Customer(String name, ArrayList<Double> transaction){
        public Customer(String name, double initialDeposit){
            this(name.toUpperCase(), new ArrayList<>(500));
            //it take primitive double then autobox add it to transaction
            transaction.add(initialDeposit);
        }
    }
    public static void main(String[]args){
        Customer bob = new Customer("bob S", 1000.0);
        System.out.println(bob);
        Bank bank = new Bank("ABA");

        bank.addNewCustomer("R Nana", 500);
        System.out.println(bank);

        bank.addTransaction("R Nana", -10.25);
        bank.addTransaction("R Nana", -75.01);
        bank.printStatement("R Nana");

        bank.addNewCustomer("bob s", 25);
        bank.addTransaction("bob S", 100);
        bank.printStatement("bob S");
    }

    public static class Bank{
        private String name;
        private ArrayList<Customer> customers = new ArrayList<>(5000);

        public Bank(String name){
            this.name = name;
        }

        private Customer getCustomer(String customerName){
            for (Customer c : customers){
                if (c.name().equalsIgnoreCase(customerName)){
                    return c;
                }
                System.out.printf("Customer (%s) wasn't found %n", customerName);
            }
            return null;
        }
        public void addNewCustomer(String customerName, double initialDeposit){
            if (getCustomer(customerName) == null){
                Customer customer = new Customer(customerName, initialDeposit);
                customers.add(customer);
                System.out.println("New Customer Added: " + customerName);
            }
        }
        @Override
        public String toString() {
            return "Bank{" +
                    "name='" + name + '\'' +
                    ", customers=" + customers +
                    '}';
        }

        public void addTransaction(String name, double transactionAmount){
            Customer customer = getCustomer(name);
            if (customer != null){
                customer.transaction().add(transactionAmount);
            }
        }

        public void printStatement(String customerName){
            Customer customer = getCustomer(customerName);
            if (customer == null){
                return;
            }
            System.out.println("-".repeat(30));
            System.out.println("Customer Name: " + customer.name());
            System.out.println("Transaction: ");
            for (double d : customer.transaction()){
                System.out.printf("$%10.2f (%s)%n", d, d < 0 ? "debit" : "credit");
            }
        }
    }
}

