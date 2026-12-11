package LmabdaResearch;

public class Main {
    public static void main(String[]args){
        Acohol jinro = new Acohol("Grape", 9.99, 1000);

        CalculatePrice total = (price, qty) -> (price * qty);
        double jinroTotal = total.calculateTotal(jinro.getPrice(), jinro.getQty());
        System.out.println(jinro.getType() + " total is: " + jinroTotal);
    }
}

