package JavaStrongFoundation;

public class Car{
    private String name;
    private String model;
    private int year;
    Car(String name, String model, int year){
        this.setName(name);
        this.setModel(model);
        this.setYear(year);
    }
    public void printOut(){
        System.out.println("JavaFundermental.Car Details: ");
        System.out.println("name: " + name + ", " + "model: " + model + ", " + "year: " + year);
    }
    public String getName(){
        return name;
    }
    public String getModel(){
        return model;
    };
    public int getYear(){
        return year;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setYear(int year){
        this.year = year;
    }
}
