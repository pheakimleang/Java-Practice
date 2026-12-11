package MasteringArray;

public class SplitStringToArray {
    static void main(String... args) {
        System.out.println("Hello World Again");
        String[] splitString = "Hello World Again".split(" ");
        printText(splitString);
    }
    public static void printText(String[] textList){
        for (String t : textList){
            System.out.println(t);
        }
    }
}
