package MasteringAbtractionAndInterfaces.Abtraction.StoreFront;

import java.util.ArrayList;

public class App {
    record OrderItem(int quantity, ProductForSale product){

    }

    static ArrayList<ProductForSale> stock = new ArrayList<>();
    public static void main(String[] args){

        stock.add(new Manga("Comedy", 100, "a very funny comedy manga"));
        stock.add(new Manga("Romance", 19.50, "a wholesome manga"));
        stock.add(new Funiture("Lamp", 120, "an old ass lamp"));
        listProducts();

        System.out.println("order 1");
        ArrayList<OrderItem> order1 = new ArrayList<>();
        addItemToOrder(order1, 0, 10);
        addItemToOrder(order1, 1, 20);
        printOrder(order1);

        System.out.println("order 2");
        ArrayList<OrderItem> order2 = new ArrayList<>();
        addItemToOrder(order2, 1, 10);
        addItemToOrder(order2, 2, 20);
        printOrder(order2);

    }
    public static void listProducts(){
        for (ProductForSale item : stock){
            item.showDetails();
        }
    }

    public static void addItemToOrder(ArrayList<OrderItem> order, int orderIndex, int qty){
        order.add(new OrderItem(qty, stock.get(orderIndex)));
    }

    public static void printOrder(ArrayList<OrderItem> order){
        double salesTotal = 0;
        for (OrderItem item : order){
            item.product().printPricedItem(item.quantity());
            salesTotal += item.product().getSalePrice(item.quantity());
        }
        System.out.printf("Sales Total = $%6.2f %n", salesTotal);
    }
}
