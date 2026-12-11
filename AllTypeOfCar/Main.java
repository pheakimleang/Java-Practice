package AllTypeOfCar;

import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Car Type [G: GasPowered, E: Electric, H: Hybrid] : ");
        String typeChoice = scanner.nextLine();
        System.out.print("Enter Car name: ");
        String carName = scanner.nextLine();
        System.out.print("Enter Description: ");
        String carDescription = scanner.nextLine();
        Car car = new Car();
        Car newCar = car.getCar(typeChoice, carName, carDescription);
        runRace(newCar);
    }
    public static void runRace(Car car){
        car.carInformation();
        car.startEngine();
        car.drive();
        car.runEngine();
    }
}
