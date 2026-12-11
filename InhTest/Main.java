package InhTest;

public class Main {
    public static void main(String[]args){
        Animal ani = new Animal("Generic Animal","huge", 50.0);
        doAnimalStuff(ani,"slow");

        Dog inushiba = new Dog("wolf", 25);
        doAnimalStuff(inushiba,"slow");

        Fish goldie = new Fish("goldie", 0.25, 2,3);
        doAnimalStuff(goldie,"fast");
    }
    public static void doAnimalStuff(Animal animal, String speed){
        animal.move(speed);
        animal.makeNoise();
        System.out.println(animal);
        System.out.println("_ _ _ _");
    }
}
