package MasteringAbtractionAndInterfaces.ISaveable;

import java.util.List;

public class Monster implements ISaveable{
    public String name;
    public int hitPoints;
    public int strength;

    public Monster(String name, int hitPoints, int strength){
        this.name = name;
        this.hitPoints = hitPoints;
        this.strength = strength;
    }

    @Override
    public String toString(){
        return String.format("Moster{name='%s', hitPoints=%d, strength=%d} %n",
                name,hitPoints,strength);
    };

    @Override
    public List<String> write() {
        return List.of(
                name,
                String.valueOf(hitPoints),
                String.valueOf(strength)
        );
    }

    @Override
    public void read(List<String> value) {
        if (value.isEmpty() || value.size() <= 0){
            return;
        }
        this.name = value.get(0);
        this.hitPoints = Integer.parseInt(value.get(1));
        this.strength = Integer.parseInt(value.get(2));
    }
}
