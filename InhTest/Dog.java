package InhTest;

public class Dog extends Animal{
    private String tailShape;
    private String earShape;

    public Dog(){};

    public Dog(String type, double weight){
        this(type,weight, "Swimmer", "Curly");
    }

    public Dog(String type, double weight, String tailShape, String earShape){
        super(type, weight < 15 ? "small" : (weight < 35 ? "medium" : "large") ,weight);
        this.tailShape = tailShape;
        this.earShape = earShape;
    }

    @Override
    public void move(String speed) {
        if (speed == "fast"){
            run();
            bark();
        } else {
            walk();
            tailwagging();
        }
        System.out.println();
    }

    @Override
    public void makeNoise() {
        if (type == "wolf"){
            System.out.print("Oww wooo");
            bark();
        }
        System.out.println();
    }

    public void bark(){
        System.out.print(" wolf");
    };
    public void run(){
        System.out.print("Dog running");
    };
    public void walk(){
        System.out.println("Dog walking");
    };
    public void tailwagging(){
        System.out.print("tail wagging");
    };

    @Override
    public String toString() {
        return "Dog{" +
                "tailShape='" + tailShape + '\'' +
                ", earShape='" + earShape + '\'' +
                "} " + super.toString();
    }
}
