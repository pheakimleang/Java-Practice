package InhTest;

public class Fish extends Animal{
    private int fin;
    private int gill;

    public Fish(){};

    public Fish(String type, double weight, int fin, int gill){
        super(type,"small",weight);
        this.fin = fin;
        this.gill = gill;
    }

    public void moveMuscle(){
        System.out.println("muscle moving");
    }
    public void moveBackfin(){
        System.out.println("backfin moving");
    }

    @Override
    public void move(String speed) {
        if (speed == "fast"){
            moveBackfin();
        }
    }

    @Override
    public String toString() {
        return "Fish{" +
                "fin=" + fin +
                ", gill=" + gill +
                "} " + super.toString();
    }
}
