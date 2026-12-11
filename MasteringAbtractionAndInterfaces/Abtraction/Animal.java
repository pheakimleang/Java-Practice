package MasteringAbtractionAndInterfaces.Abtraction;

abstract class Mammal extends Animal{

    public Mammal(String type, String size, double weight){
        super(type, size, weight);
    }

    @Override
    public void move(String speed){
        System.out.print(getImplicitName() + " ");
        System.out.println(speed.equalsIgnoreCase("slow") ? "walks" : "runs");
    }

    public abstract void shedHair();
}

public abstract class Animal {
    protected String type;
    protected String size;
    protected double weight;

    public Animal(String type, String size, double weight){
        this.type = type;
        this.size = size;
        this.weight = weight;
    }

    public abstract void move(String speed);
    public abstract void makeNoise();

    public final String getImplicitName(){
        return getClass().getSimpleName() + " (" + type + ")";
    }

}
