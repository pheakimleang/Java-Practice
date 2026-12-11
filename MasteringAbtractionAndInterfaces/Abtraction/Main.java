package MasteringAbtractionAndInterfaces.Abtraction;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Dog dog = new Dog("Wolf", "big", 100);
        Fish fish = new Fish("GoldFish", "small", 2);

        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(dog);
        animals.add(fish);
        animals.add(new Dog("German Shepard", "Big", 150));
        animals.add(new Fish("Goldfish", "small", 1));
        animals.add(new Fish("Barracuda", "small", 20));
        animals.add(new Dog("Pug", "small", 20));
        animals.add(new Horse("Clydesdale", "large", 1000));

        for (Animal eachAnimal : animals){
            doAnimalStuff(eachAnimal, "fast");
        }
    }

    public static void doAnimalStuff(Animal animal, String move){
        animal.makeNoise();
        animal.move(move);
        if (animal instanceof Mammal currentMammal){
            currentMammal.shedHair();
        }
    }
}
