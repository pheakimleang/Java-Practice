package JavaStrongFoundation;

public class Employee{
    String name;
    int age;
    String designation;
    double salary;
    public Employee(String name, int age, String designation, double salary){
        this.setName(name);
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public void printEmployeeDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary + "$");
    };
}
