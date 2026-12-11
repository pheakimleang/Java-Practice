package InheritancePractice;

public class Dog extends Animal{
    private String earShape;
    private String tailShape;

    public Dog(){};

    public Dog(String type, double weight){
        this(type,weight,"Perky","Curly");
    }

    public Dog(String type, double weight, String earShape, String tailShape){
        super(type,weight < 15 ? "small" : (weight < 35 ? "medium" : "large"),weight);
        this.earShape = earShape;
        this.tailShape = tailShape;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "earShape='" + earShape + '\'' +
                ", tailShape='" + tailShape + '\'' +
                "} " + super.toString();
    }

    @Override
    public void move(String speed) {
        super.move(speed);
        if (speed == "fast"){
            run();
            bark();
        } else {
            walk();
            wagTail();
        }
        System.out.println();
    }

    @Override
    public void makeNoise() {
        if (type == "wolf"){
            System.out.print("Owww woooo");
        }
        bark();
        System.out.println();
    }

    public void bark(){
        System.out.print(" Wolf");

    }

    public void run(){
        System.out.println("Dog running");
    }

    public void walk(){
        System.out.println("Dog walking");
    }

    public void wagTail(){
        System.out.print("Tail wagging");
    }
}
