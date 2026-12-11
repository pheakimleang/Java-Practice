package MasteringAbtractionAndInterfaces.Abtraction.StoreFront;

public class Manga extends ProductForSale{
    public Manga(String type, double price, String description){
        super(type, price, description);
    }

    @Override
    public void showDetails() {
        System.out.printf("Product type %s Price $%.2f (%s) %n", type, price,description);
    }
}
