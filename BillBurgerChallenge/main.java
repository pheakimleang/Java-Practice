package BillBurgerChallenge;

public class main {
    public static void main(String[]arg){
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("MealOrder type: ");
//        String mealType = scanner.nextLine();
//        System.out.print("Drink Name: ");
//        String drinkType = scanner.nextLine();
//        System.out.print("Drink Size: ");
//        String drinkSize = scanner.nextLine();
//        System.out.print("Side Dish: ");
//        String sideStype = scanner.nextLine();
//        if (mealType.equalsIgnoreCase("deluxe")){
//            MealOrder deluxeMeal = new MealOrder(mealType, drinkType, sideStype);
//            deluxeMeal.setDrinkSize(drinkSize);
//            System.out.print("extra topping 1: ");
//            String extra1 = scanner.nextLine();
//            System.out.print("extra topping 2: ");
//            String extra2 = scanner.nextLine();
//            System.out.print("extra topping 3: ");
//            String extra3 = scanner.nextLine();
//            System.out.print("extra topping 4: ");
//            String extra4 = scanner.nextLine();
//            System.out.print("extra topping 5: ");
//            String extra5 = scanner.nextLine();
//            deluxeMeal.addBurgerTopping(extra1,extra2,extra3,extra4,extra5);
//            deluxeMeal.printItemizedList();
//        } else if (mealType.equalsIgnoreCase("regular")){
//            MealOrder regularMeal = new MealOrder();
//            System.out.print("extra topping 1: ");
//            String extra1 = scanner.nextLine();
//            System.out.print("extra topping 2: ");
//            String extra2 = scanner.nextLine();
//            System.out.print("extra topping 3: ");
//            String extra3 = scanner.nextLine();
//            regularMeal.setDrinkSize(drinkSize);
//            regularMeal.addBurgerTopping(extra1,extra2,extra3);
//            regularMeal.printItemizedList();
//        }

//        Burger burger = new Burger("regular", 4.00);
//        burger.addTopping("BACON", "CHEESE", "MAYO");
//        burger.printItem();

//        MealOrder regularMeal = new MealOrder();
//        regularMeal.addBurgerTopping("BACON", "CHEESE", "MAYO");
//        regularMeal.setDrinkSize("LARGE");
//        regularMeal.printItemizedList();
//
//        MealOrder secondMeal = new MealOrder("turkey", "7-up", "chili");
//        secondMeal.addBurgerTopping("LETTUCE", "CHEESE", "MAYO");
//        secondMeal.setDrinkSize("SMALL");
//        secondMeal.printItemizedList();

        MealOrder deluxeMeal = new MealOrder("deluxe", "7-up", "chili");
        deluxeMeal.addBurgerTopping("AVOCADO", "BACON", "LETTUCE", "CHEESE", "MAYO");
        deluxeMeal.setDrinkSize("SMALL");
        deluxeMeal.printItemizedList();

//        MealOrder deluxeMeal = new MealOrder("deluxe", "7-ups", "chili");
//        deluxeMeal.addBurgerTopping("AVOCADO", "BACON", "LETTUCE", "CHEESE", "MAYO");
//        deluxeMeal.setDrinkSize("SMALL");
//        deluxeMeal.printItemizedList();
    }
}
