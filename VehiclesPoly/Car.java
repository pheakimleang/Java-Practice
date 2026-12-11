package VehiclesPoly;

public class Car {
    private boolean engine;
    private int cylinders;
    private String name;
    private int wheels;

    public Car(int cylinders, String name){
        this.cylinders = cylinders;
        this.name = name;
        this.engine = true;
        this.wheels = 4;
    }

    public void startEngine(){
        System.out.println(getClass().getSimpleName() + " Engine Is Starting ...");
    }

    public void accelerate (){
        System.out.println(getClass().getSimpleName() + " Is Accelerate ...");
    }

    public void brake (){
        System.out.println(getClass().getSimpleName() + " Is Braking ...");
    };

    public int getCylinders(){
        return cylinders;
    }

    public String getName(){
        return name;
    }

    public void carFunction(){
        startEngine();
        accelerate();
        brake();
    }
}
