package Challenge;

import java.util.Scanner;
public class LoginDigitNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String setUsername = "";
        String setPassword = "";
        do {
            System.out.print("set your username: ");
            setUsername = scanner.nextLine();
            System.out.print("set your password: ");
            setPassword = scanner.nextLine();
            try {
                Integer.parseInt(setPassword);
            } catch (NumberFormatException e) {
                System.out.println("Password must be numbers only. Try again.");
                setPassword = "";
            }
        } while (setUsername.isEmpty() || setPassword.isEmpty());
        int passwordAsInt = sumDigit(Integer.parseInt(setPassword));
        String username;
        int password;
        do {
            System.out.print("Login username: ");
            username = scanner.next();
            System.out.print("Login Password: ");
            password = sumDigit(scanner.nextInt());
        }while (password != passwordAsInt || !username.equals(setUsername));
        System.out.println("");
        System.out.println("#      Login Succes      #");
        System.out.println("");
        System.out.println(".....welcome administrator: " + username);
    }
    public static int sumDigit(int number){
        int sum = 0;
        while (number > 9){
            sum += (number % 10);
            number = (number / 10);
        }
        sum += number;
        return sum;
    }
}
