package MasteringAbtractionAndInterfaces.Abtraction.StoreFront;

public abstract class ProductForSale {
    protected String type;
    protected double price;
    protected String description;

    public ProductForSale(String type, double price, String description){
        this.type = type;
        this.price = price;
        this.description = description;
    }

    public void printPricedItem(int qty){
        System.out.printf("%d qty, type %s each  $%.2f (%s) %n", qty, type, price, description);
    }

    public double getSalePrice(int qty){
        return qty * price;
    }

    public abstract void showDetails();
}
