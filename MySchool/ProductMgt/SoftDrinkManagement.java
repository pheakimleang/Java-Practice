package MySchool.ProductMgt;

import java.util.ArrayList;
import java.util.List;

public class SoftDrinkManagement implements ProductCRUD{
    List<Product> drinks = new ArrayList<>();

    @Override
    public void add(int id, String name, double price, int qty){
        Product found = findProduct(id);
        if (found == null){
            drinks.add(new SoftDrink(id,name,price,qty));
            System.out.println(Color.CYAN + "Drink Add Successfully" + Color.RESET);
        }
        System.out.println(Color.RED + "Drink already exist" + Color.RESET);
    }

    @Override
    public void update(int productId, String productName, Double productPrice, int productQty) {
        Product found = findProduct(productId);
        if (found == null){
            System.out.println(Color.RED + "not exist in the stock" + Color.RESET);
        }
        found.setProductName(productName);
        found.setProductPrice(productPrice);
        found.setProductQty(productQty);
        System.out.println(Color.CYAN + "Drink updated successfully" + Color.RESET);
    }

    @Override
    public void show(int productId) {
        System.out.println("=".repeat(50));
        if (findProduct(productId) == null){
            System.out.println(Color.RED + "drink not exit in stock" + Color.RESET);
            System.out.println("=".repeat(50));
            return;
        }
        System.out.println(findProduct(productId));
        System.out.println("=".repeat(50));
    }

    @Override
    public void showAll() {
        double total = 0;
        for (Product eachDrink : drinks){
            total += eachDrink.getAmount();
            System.out.println("=".repeat(50));
            System.out.println(eachDrink);
        }
        System.out.println("=".repeat(50));
        System.out.printf("Total: $%.2f %n", total);
    }

    @Override
    public boolean remove(int productId) {
        Product found = findProduct(productId);
        if (found == null){
            System.out.println(Color.RED + "Drink you want to remove is not exist" + Color.RESET);
            return false;
        }
        System.out.println(Color.CYAN + "Drink removed successfully" + Color.RESET);
        drinks.remove(found);
        return true;
    }

    @Override
    public Product findProduct(int productId) {
        for (Product eachDrink : drinks){
            if (eachDrink.getProductId()==productId){
                return eachDrink;
            }
        }
        return null;
    }

    @Override
    public void removeAll() {
        System.out.println(Color.CYAN + "All drinks removed from stock successfully" + Color.RESET);
        drinks.clear();
    }
}
