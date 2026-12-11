package JavaStrongFoundation;

public class OopPolymorphism {
    public static void main (String[]args){
        Student student1 = new Student("nana", 23, "clever");
        student1.printDetails();
        student1.printDetails(true);
    }
    public static class Student{
        String name;
        int rollNo;
        String section;
        Student(String name,int rollNo, String section){
        this.name = name;
        this.rollNo = rollNo;
        this.section = section;
        }
        public void printDetails(){
            System.out.println("Student Details: ");
            System.out.println(name + ", " + rollNo + ", " + section);
        }
        public void printDetails(Boolean hideSection){
            System.out.println("Student Details: ");
            System.out.println(name + " And " + rollNo + " And " +  (hideSection ? "" : section));
        }
    }
}