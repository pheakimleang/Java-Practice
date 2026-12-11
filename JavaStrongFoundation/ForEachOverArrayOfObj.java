package JavaStrongFoundation;

public class ForEachOverArrayOfObj {
    public static void main (String[]args){
        Student[] students = {new Student("reiy" , 3)};
        System.out.println(students[0]);
    }
    static class Student{
        String name;
        int rollNo;
        Student(String name, int rollNo){
            this.name = name;
            this.rollNo = rollNo;
        }
        @Override
        public String toString(){
            return "[ " + this.name + ", " + this.rollNo + " ]";
        }
    }
}
