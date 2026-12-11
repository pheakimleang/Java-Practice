package MasteringAbtractionAndInterfaces.Abtraction;

public class Dog extends Mammal{

    public Dog(String type, String size, double weight){
        super(type, size, weight);
    }

    @Override
    public void move(String speed){
        if (speed.equalsIgnoreCase("slow")){
            System.out.println("walking");
        } else {
            System.out.println("running");
        }
    };

    @Override
    public void makeNoise(){
        if(type.equalsIgnoreCase("Wolf")){
            System.out.print(getImplicitName() + " Howling! ");
        } else {
            System.out.print(getImplicitName() + " Woof! ");
        }
    }

    @Override
    public void shedHair(){
        System.out.println(getImplicitName() + " shed hair all the time");
    }
}
