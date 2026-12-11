package EncapsulationChallenge;

public class Main {
    public static void main(String[]args){
        Printer printer = new Printer(50, true);
        System.out.println("initial page count = " + printer.getPagesPrinted());

        int pagePrinted = printer.printPage(5);
        System.out.printf("Current Job Pages: %d, Printer Total: %d %n",
                pagePrinted, printer.getPagesPrinted());

        pagePrinted = printer.printPage(10);
        System.out.printf("Current Job Pages: %d, Printer Total: %d %n",
                pagePrinted, printer.getPagesPrinted());
    }
}
