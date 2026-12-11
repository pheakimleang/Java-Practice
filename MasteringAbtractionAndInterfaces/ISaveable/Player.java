package MasteringAbtractionAndInterfaces.ISaveable;

import java.util.List;

public class Player implements ISaveable{
    private String name;
    private String weapon;
    private int hitPoints;
    private int strength;

    public Player(String name, int hitPoints, int strength, String weapon){
        this.name = name;
        this.hitPoints = hitPoints;
        this.strength = strength;
        this.weapon = weapon;
    }

    public Player(String name, int hitPoints, int strength){
        this(name, hitPoints, strength, "sword");
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getWeapon(){
        return weapon;
    }

    public void setWeapon(String weapon){
        this.weapon = weapon;
    }

    public int getHitPoints(){
        return hitPoints;
    }

    public void setHitPoints(int hitPoints){
        this.hitPoints = hitPoints;
    }

    public int getStrength(){
        return strength;
    }

    public void setStrength(int strength){
        this.strength = strength;
    }

    @Override
    public String toString(){
        return String.format("Player{name='%s', " +
                "hitPoints=%d, " +
                "strength=%d, " +
                "weapon='%s'} %n",
                getName(), getHitPoints(),
                getStrength(), getWeapon());
    }
    //List.Of() will store each String value
    //into List<String> collection
    @Override
    public List<String> write() {
        return List.of(
                getName(),
                String.valueOf(getHitPoints()),
                String.valueOf(getStrength()),
                getWeapon()
        );
    }
    //to access the Collection of List<String>
    //via it index example value.get()
    @Override
    public void read(List<String> value) {
        if (value == null || value.size() <= 0){
            return;
        }
        this.name = value.get(0);
        this.hitPoints = Integer.parseInt(value.get(1));
        this.strength = Integer.parseInt(value.get(2));
        this.weapon = value.get(3);
    }
}
