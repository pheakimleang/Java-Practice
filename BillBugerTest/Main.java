package BillBugerTest;

public class Main {
    static void main() {
        Item item = new Item("DRINK","coca", 3.00);
        item.printItem();
        item.setSize("SMALL");
        item.printItem();
        item.setSize("LARGE");
        item.printItem();
    }
}
