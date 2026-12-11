package JavaStrongFoundation;

public class OopEncapsulation {
    public static void main (String[]args){
        Car car = new Car("Lixus 570" , "L-Serie", 2026);
        car.setName("Lixus 3300");
        car.printOut();
        System.out.println(car.getName());
        Car car2 = new Car("Supra", "Toyota", 2000);

        Employee emp = new Employee("reiy", 20,"Software Engineer", 2000);
        emp.printEmployeeDetails();
        System.out.println(emp.getName());
        emp.setName("A.reiy");
        emp.printEmployeeDetails();
    }
    public static class Car{
        private String name;
        private String model;
        private int year;
        Car(String name, String model, int year){
            this.setName(name);
            this.setModel(model);
            this.setYear(year);;
        }
        //get method
        public String getName(){
            return name;
        };
        public String getModel(){
            return model;
        };
        public int getYear(){
            return year;
        }
        //set method
        public void setName(String name){
          this.name = name;
        };
        public void setModel(String model){
            this.model = model;
        }
        public void setYear(int year){
            this.year = year;
        }

        public void printOut(){
            System.out.println("JavaFundermental.Car Name: "+name +" JavaFundermental.Car model: "+ model + " Year: " + year);
        }
    }
}
