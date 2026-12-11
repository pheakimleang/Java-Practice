package EncapsulationChallenge;

public class Printer1 {
    private int tonerLevel;
    private int pagesPrinted;
    private boolean duplex;

    public Printer1(int tonerLevel, boolean duplex){
        this.pagesPrinted = 0;
        this.tonerLevel = (tonerLevel >= 0 && tonerLevel <= 100) ? tonerLevel : -1;
        this.duplex = duplex;
    }

    public int addToner(int tonerAmount){
        int tempToner = tonerLevel + tonerAmount;
        if (tempToner < 0 || tempToner > 100){
            return -1;
        }
        tonerLevel += tonerAmount;
        return tonerLevel;
    }

    public int printPages (int pages){
        int jobpage = (duplex) ? pages / 2 + pages % 2 : pages;
        pagesPrinted += jobpage;
        return jobpage;
    }

    public int getPagesPrinted(){
        return pagesPrinted;
    }
}
