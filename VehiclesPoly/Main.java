package VehiclesPoly;

public class Main {
    public static void main(String[]args){
        Car car = new Car(8,"Base JavaFundermental.Car");
        car.carFunction();
        System.out.println("-".repeat(25));
        Mitsubishi mitsubishi = new Mitsubishi(6, "Outlander VRX");
        mitsubishi.carFunction();
        System.out.println("-".repeat(25));
        Ford ford = new Ford(6, "Ford Falcon");
        ford.carFunction();
        System.out.println("-".repeat(25));
        Holden holden = new Holden(6,"Holden Commodore");
        holden.carFunction();
    }
}
