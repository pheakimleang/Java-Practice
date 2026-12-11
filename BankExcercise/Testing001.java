package BankExcercise;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class Testing001 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);
        String filepath = "user.csv";
        System.out.println("----- Welcome to our Banking System -----");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exist");
        int choice;
        do {
        System.out.print("Please Select your choice: ");
        choice = scanner.nextInt();
        } while(choice != 1 && choice != 2 && choice != 3);
        switch (choice){
            case 1: {
                System.out.println("----- Login Form -----");
                System.out.print("Enter username: ");
                String username = scanner.next();
                System.out.print("Enter password: ");
                String password = scanner.next();
                try {
                    Scanner file = new Scanner(new FileReader(filepath));
                    String line = file.nextLine();
                    String[] parts = line.split(",");
                    if (parts[0].equals(username) && parts[1].equals(password)) {
                        System.out.println("----- Login Successfully ------ ");
                    } else {
                        System.out.println("Wrong username or password");
                    }
                    file.close();
                } catch (IOException e) {
                    System.out.println("File not found!");
                }
                break;
            }
            case 2: {
                System.out.println("----- Register Form -----");
                System.out.print("Enter your Name: ");
                String registerName = scanner.next();

                System.out.print("Create your password: ");
                int password = scanner.nextInt();

                System.out.print("Enter your Email: ");
                String registerEmail = scanner.next();

                System.out.print("Enter your Phone: ");
                String registerPhone = scanner.next();

                System.out.print("Funding Balance: ");
                double registerBalance = scanner.nextDouble();
                BankAccount newAccount = new BankAccount(registerName, password, registerEmail, registerPhone, registerBalance);
                BankAccount.accounts.add(newAccount);
                System.out.println("-------------------------------------------------");
                System.out.println("Account Register Successfully!");

                try(FileWriter writer = new FileWriter(filepath, true)){
                    writer.write(registerName + "," + password + "," + registerEmail + "," + registerPhone + "\n");
                }catch(IOException e){
                    System.out.println("Something went Wrong!");
                }

                newAccount.printBank();
                break;
            }
            case 3: {
                System.out.println("Existing...");
                System.exit(1);
            }
        }
    }
}
