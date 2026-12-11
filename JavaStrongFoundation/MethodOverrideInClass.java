package JavaStrongFoundation;

public class MethodOverrideInClass {
    public static void main (String[]args) {
        Animal animal = new Animal();
        animal.speak();
        Dog dog = new Dog();
        dog.speak();
    }
    public static class Animal{
        void speak(){
            System.out.println("animal speak");
        }
    }
    public static class Dog extends Animal{
        @Override
        void speak(){
            System.out.println("the dog goes bark woof woof");
        }
    }
}
