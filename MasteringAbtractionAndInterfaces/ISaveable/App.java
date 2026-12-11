package MasteringAbtractionAndInterfaces.ISaveable;

import java.util.List;

public class App {
    public static void main(String[] args){
        Player reiy = new Player("phea kimleang", 100, 300, "polearm");
        Player nana = new Player("nana",100, 250, "catalyst");
        Player mean = new Player("phea kimmean", 90, 250);

        Monster goblin = new Monster("Giant Goblin", 60, 30);
        System.out.println(goblin.write());
        System.out.println(goblin);

        //return list.of() Player
        System.out.println(reiy.write());
        //modified toString method inside Player class
        System.out.println(reiy.toString());
        //
        List<String> reiyData = reiy.write();

        Player evolutionReiy = new Player("test",100, 300);
        System.out.println(evolutionReiy.write());
        evolutionReiy.read(reiyData);
        System.out.println(evolutionReiy.write());
        System.out.println(evolutionReiy.toString());

    }
}
