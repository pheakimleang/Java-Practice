package JavaStrongFoundation;

public class JavaStackAndHeap {
    public static void main(String[] args) {
        //create new method
        Calculator test = new Calculator();
        test.add(20,30);
        System.out.println("the value of test: " + test.result);
        System.out.println("the total value: " + test.total);
    }
}
class Calculator{
    int result = 0;
    int total = result + 1000;
    public int add(int n1, int n2) {
        result = n1 + n2;
        return result;
    }
}