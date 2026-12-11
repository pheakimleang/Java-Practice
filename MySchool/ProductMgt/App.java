package MySchool.ProductMgt;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        SoftDrinkManagement drinkShop = new SoftDrinkManagement();

        Scanner scanner = new Scanner(System.in);
        while (true){
            action();
            System.out.print("=> Enter an options: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> {
                    System.out.println("=".repeat(50));
                    System.out.print("How many drink you want to insert: ");
                    int num = Integer.parseInt(scanner.nextLine());
                    System.out.println("=".repeat(50));

                    for (int i = 1; i <= num; i++) {
                        System.out.print("Enter id: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter price: ");
                        double price = scanner.nextDouble();

                        System.out.print("Enter qty: ");
                        int qty = scanner.nextInt();
                        scanner.nextLine();

                        drinkShop.add(id, name, price, qty);
                        System.out.println("=".repeat(50));
                    }
                }
                case 2-> {
                    System.out.print("Enter id: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter qty: ");
                    int qty = scanner.nextInt();
                    scanner.nextLine();

                    drinkShop.update(id, name, price, qty);
                }
                case 3-> {
                    System.out.print("Enter id: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    drinkShop.show(id);
                }
                case 4-> {
                    drinkShop.showAll();
                }
                case 5-> {
                    System.out.print("Enter id: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    drinkShop.remove(id);
                }
                case 6-> {
                    drinkShop.removeAll();
                }
                case 7-> {
                    System.out.print(Color.RED + "Application Exit..." + Color.RESET);
                    System.exit(0);
                }
            }
        }
    }
    public static void action() {
        String textBlock = """
        1. Add
        2. Update
        3. Show
        4. Show All
        5. Remove
        6. Remove All
        7. Exit
        """;
        System.out.println(textBlock);
    }
}
