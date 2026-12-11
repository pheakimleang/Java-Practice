package CoffeeMachine;

public class CoffeeMachine {
    private String coffeeName;
    private boolean power;
    protected int waterLevel;
    protected int beanLevel;
    protected int milkLevel;
    private double temperature;
    private String coffeeStrength;
    private String cupSize;

    public CoffeeMachine(int waterLevel, int beanLevel, int milkLevel){
        this.waterLevel = waterLevel;
        this.beanLevel = beanLevel;
        this.milkLevel = milkLevel;
    }

    public CoffeeMachine(boolean power, int waterLevel, int beanLevel,
                         int milkLevel, double temperature, String coffeeStrength, String cupSize){
        this.power = power;
        this.waterLevel = waterLevel;
        this.beanLevel = beanLevel;
        this.milkLevel = milkLevel;
        this.temperature = temperature;
        this.coffeeStrength = coffeeStrength;
        this.cupSize = cupSize;
    }

    public void turnOn(){
        System.out.printf("%s turning on ...", getClass().getSimpleName());
    }

    public void turnOff(){
        System.out.printf("%s turning off...", getClass().getSimpleName());
    }

    public void selectCoffee(String type){

    }

    public void makeCoffee(){

    }

    public void useWater(int amount){
        waterLevel -= amount;
        System.out.println(amount + "ml of water used, " + waterLevel + " remaining...");
    }

    public void useBean(int amount){
        beanLevel -= amount;
        System.out.println(amount + "g of beans used, " + beanLevel + " remaining...");
    }

    public void useMilk(int amount){
        milkLevel -= amount;
        System.out.println(amount + "ml of milk used, " + milkLevel + " remaining...");
    }

    public void grindBean(){

    }

    public void heatWater(){

    }

    public void addMilk(){

    }

    public void refillWater(int amount){

    }

    public void refillBean(int amount){

    }

    public void refillMilk(int amount){

    }

    public void cleanMachine(){

    }

    public void displayStatus(){

    }
}
class Espresso extends CoffeeMachine{

    public Espresso(int waterLevel, int beanLevel, int milkLevel){
        super(waterLevel,beanLevel,milkLevel);
    }

    public void makeCoffee(int water, int bean, int milk){

    }
}
