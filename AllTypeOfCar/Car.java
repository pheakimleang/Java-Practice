package AllTypeOfCar;

public class Car {
    protected String name;
    private String description;

    public Car(String name, String description){
        this.name = name;
        this.description = description;
    }
    public Car (){};

    public void carInformation(){
        System.out.println("Car Name: " + name);
        System.out.println("Car Type: " + getClass().getSimpleName());
        System.out.println("Model Description: " + description);
    };

    public void startEngine(){
        System.out.printf("%s -> Engine is Starting ...%n",getClass().getSimpleName());
    }

    public void runEngine(){
        System.out.printf("%s -> Engine is Running ...%n", getClass().getSimpleName());
    }

    public void drive(){
        System.out.printf("%s -> Accelerating ...%n", name);

    }

    public Car getCar(String type, String name,String description){
        return switch(type.toUpperCase().charAt(0)){
            case 'G' -> new gasEngine(name,description);
            case 'E' -> new Electric(name,description);
            case 'H' -> new Hybrid(name,description);
            default -> new Car(name,description);
        };
    }
}

class gasEngine extends Car{
    private int cylinder;
    private int avgKmPerLiters;

    public gasEngine(String name, String description){
        super(name,description);
        this.cylinder = 6;
        this.avgKmPerLiters = 214;
    }

    public void startEngine(){
        System.out.printf("%s -> %d cylinder are fired up Engine is ready!...%n",getClass().getSimpleName(),cylinder);
    }

    public void runEngine(){
        System.out.printf("%s -> Engine is Running ...%n", getClass().getSimpleName());
    }

    public void drive(){
        System.out.printf("%s -> Accelerating %dKm PerLiters...%n", name, avgKmPerLiters);
        runEngine();
    }
}


class Electric extends Car{
    private int battery;
    private int avgKmPerBattery;

    public Electric(String name, String description){
        super(name,description);
        this.battery = 6;
        this.avgKmPerBattery = 214;
    }

    public void startEngine(){
        System.out.printf("%s -> %d batterys is ready!...%n",getClass().getSimpleName(), battery);
    }

    public void runEngine(){
        System.out.printf("%s -> BEV is Running ...%n", getClass().getSimpleName());
    }

    public void drive(){
        System.out.printf("%s -> Accelerating %dKmPerLiters...%n", name, avgKmPerBattery);
        runEngine();
    }
}

class Hybrid extends Car{
    private int battery;
    private int cylinder;
    private int avgKmPerBattery;

    public Hybrid(String name, String description){
        super(name,description);
        this.battery = 3;
        this.cylinder = 3;
        this.avgKmPerBattery = 122;
    }

    public void startEngine(){
        System.out.printf("%s -> %d batterys and %d cylinder is ready!...%n",getClass().getSimpleName(), battery,cylinder);
    }

    public void runEngine(){
        System.out.printf("%s -> BEV is Running ...%n", getClass().getSimpleName());
    }

    public void drive(){
        System.out.printf("%s -> Accelerating %dKmPerLite And rs%n", name, avgKmPerBattery);
        runEngine();
    }
}