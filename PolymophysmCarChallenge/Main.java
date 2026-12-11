package PolymophysmCarChallenge;

public class Main {
    public static void main(String[]args){
//        JavaFundermental.Car car = new JavaFundermental.Car("2022 Blue Ferrari 296 GTS");
//        runRace(car);
//        System.out.println("-".repeat(25));
//        JavaFundermental.Car ferrari = new GasPoweredCar("2022 Blue Ferrari 296 GTS",
//                15.4,75);
//        runRace(ferrari);
//        System.out.println("-".repeat(25));
//        JavaFundermental.Car hybrid = new HybridCar("Toyota Prius 2026", 100, 5,3);
//        runRace(hybrid);
//        System.out.println("-".repeat(25));
//        JavaFundermental.Car tesla = new ElectricCar("2022 Red Tesla Model 3", 568, 7);
//        runRace(tesla);
//        System.out.println("-".repeat(25));
//        JavaFundermental.Car ferrariHybrid = new HybridCar("2022 Blacck Ferrari SF90 Stradale", 16, 8, 8);
//        runRace(ferrariHybrid);
        Car car = Car.getCar("H","prius");
        runRace(car);
    }
    public static void runRace(Car car){
        car.startEngine();
        car.drive();
    }
}
