package MasteringAbtractionAndInterfaces.Abtraction.StoreFront;

public class Funiture extends ProductForSale{
    public Funiture(String type, double price, String description){
        super(type, price, description);
    }

    @Override
    public void showDetails(){
        System.out.printf("Product type %s Price $%.2f (%s) %n", type, price,description);
    }
}
