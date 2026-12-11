package InheritancePractice;

public class Fish extends Animal{
    private int fin;
    private int gill;

    public Fish(){}

    public Fish(String type, double weight, int fin, int gill){
        super(type,"small",weight);
        this.fin = fin;
        this.gill = gill;
    }

    public void moveMuscle(){
        System.out.println("Muscle moving");
    }

    public void moveBackFin(){
        System.out.println("Backfin moving");
    }

    public void move(String speed){
        super.move(speed);
        if (speed == "fast"){
            moveBackFin();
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
