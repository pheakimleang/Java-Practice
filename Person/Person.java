package Person;

public class Person {
    private String name;

    public Person(String name){
        this.name = name;
    }

    public void personInfo(){
        String instanceName = this.getClass().getSimpleName();
        System.out.println(name + " is a " + instanceName);
    }

    public static Person initPerson(String type, String name){
        return switch(type.toUpperCase().charAt(0)){
            case 'S' -> new Student(name);
            case 'I' -> new Intern(name);
            case 'E' -> new Employee(name);
            default -> new Person(name);
        };
    }
}

class Student extends Person{
    public Student(String name){
        super(name);
    }
    @Override
    public void personInfo(){
        super.personInfo();
        System.out.printf(" ..%s%n".repeat(3),
                "is a college student",
                "major in IT programming",
                "a very curiousity student with obssesion in coding");
    }
}

class Intern extends Person{
    public Intern(String name){
        super(name);
    }
    @Override
    public void personInfo(){
        super.personInfo();
        System.out.printf(" ..%s%n".repeat(3),
                "is a third year intern student",
                "resilience curiousity and coding obssesion",
                "he just want to write code");
    }
}

class Employee extends Person{
    public Employee(String name){
        super(name);
    }
    @Override
    public void personInfo(){
        super.personInfo();
        System.out.printf(" ..%s%n".repeat(3),
                "is a full employee",
                "is a software engineer",
                "again he just love to code");
    }
}
