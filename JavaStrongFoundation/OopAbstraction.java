package JavaStrongFoundation;

public class OopAbstraction {
    public static void main (String[]args){
        Car car = new Car("White");
        car.printDetails();
        car.startEngine();
    }
    abstract static class Vihecle{
        public void startEngine(){
            System.out.println("Engine Started");
        }
    }
    public static class Car extends Vihecle{
        private String color;
        public Car(String color){
            this.color = color;
        }
        public void printDetails(){
            System.out.println("JavaFundermental.Car Color: " + this.color);
        }
    }
}