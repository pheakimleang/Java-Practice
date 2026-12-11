package EncapsulationChallenge;

public class Main1 {
    public static void main(String[]args){
        Printer1 printerHP = new Printer1(70,false);
        Printer1 printerDP = new Printer1(50, true);
        System.out.printf("Initialized pages : %d %n", printerHP.getPagesPrinted());
        System.out.printf("Add  30 toner: %d %n", printerHP.addToner(30));
        System.out.printf("Add more 40 toner: %d %n", printerHP.addToner(40));

        System.out.printf("pages to be print (duplex-off): %d %n", printerHP.printPages(5));
        System.out.printf("pages to be print (duplex-off): %d %n", printerHP.printPages(10));
        System.out.printf("pages to be print (duplex-on): %d %n", printerDP.printPages(5));
        System.out.printf("pages to be print (duplex-on): %d %n", printerDP.printPages(10));

        System.out.printf("Total pages printed: %d%n", printerHP.getPagesPrinted());
        System.out.printf("Total pages printed: %d%n", printerDP.getPagesPrinted());
    }
}
