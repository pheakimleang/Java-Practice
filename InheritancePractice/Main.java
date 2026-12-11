package InheritancePractice;

public class Main {
    public static void main(String[]args) {
        Animal animal = new Animal("Generic Animal", "Huge", 50);
        doAnimalStuff(animal,"slow");

        Dog inuchiba = new Dog("wolf", 30);
        doAnimalStuff(inuchiba,"medium");

        Fish goldie = new Fish("golden",0.25,4,2);
        doAnimalStuff(goldie,"fast");
    }
    public static void doAnimalStuff(Animal ani, String speed){
        ani.makeNoise();
        ani.move(speed);
        System.out.println(ani);
        System.out.println("_ _ _ _");
    }
}
