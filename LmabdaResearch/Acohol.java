package LmabdaResearch;

public class Acohol extends Drink implements CalculatePrice{

    public Acohol(String name, double price, int qty) {
        super(name, price, qty);
    }

    @Override
    public double calculateTotal(double price, int qty) {
        return 0;
    }


}
