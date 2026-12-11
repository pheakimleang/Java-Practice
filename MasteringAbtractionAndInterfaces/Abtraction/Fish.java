package MasteringAbtractionAndInterfaces.Abtraction;

public class Fish extends Animal{

    public Fish(String type, String size, double weight){
        super(type, size, weight);
    }

    @Override
    public void move(String speed){
        if (speed.equalsIgnoreCase("slow")){
            System.out.println("swimming lazy");
        } else {
            System.out.println("darting frantically");
        }
    };

    @Override
    public void makeNoise(){
        if(type.equalsIgnoreCase("goldfish")){
            System.out.print(getImplicitName() + " blob! ");
        } else {
            System.out.print(getImplicitName() + " splash! ");
        }
    }
}
