package MasteringAbtractionAndInterfaces.Abtraction;

public class Horse extends Mammal{

    public Horse(String type, String size, double weight){
        super(type, size, weight);
    }

    @Override
    public void shedHair(){
        System.out.println(getImplicitName() + " sheds hair in the spring");
    }

    @Override
    public void makeNoise() {

    }
}
