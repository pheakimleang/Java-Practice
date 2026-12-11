package StringMethod;

public class StringMethod01 {
    public static void main(String[] args) {
        printInformation("Hello World");
        printInformation("");
        printInformation("             ");

        String helloWorld = "Hello World";
        System.out.printf("index of r = %d %n", helloWorld.indexOf('r'));
        System.out.printf("index of World = %d %n", helloWorld.indexOf("World"));

        System.out.println("_ _ _ _");
        System.out.printf("First index of l = %d %n", helloWorld.indexOf('l'));
        System.out.printf("Last index of l = %d %n", helloWorld.lastIndexOf('l'));

        System.out.println("_ _ _ _");
        System.out.printf("First index of l = %d %n", helloWorld.indexOf('l', 3));
        System.out.printf("Last index of l = %d %n", helloWorld.lastIndexOf('l', 8));
        System.out.println("_ _ _ _");
        //
        String helloWorldLower = helloWorld.toLowerCase();
        if (helloWorld.equals(helloWorldLower)) {
            System.out.println("Value match exactly");
        }
        if (helloWorld.equalsIgnoreCase(helloWorldLower)) {
            System.out.println("Value match when ignoring case");
        }
            System.out.println("_ _ _ _");
        if (helloWorld.startsWith("Hello")){
            System.out.println("String starts with -Hello-");
        }
        if (helloWorld.endsWith("World")){
            System.out.println("String end with -World-");
        }
        if (helloWorld.contains("World")){
            System.out.println("String contains -World-");
        }
        if (helloWorld.contentEquals("Hello World")){
            System.out.println("Value match exactly -Hello World-");
        }

    }
    public static void printInformation(String string){
        int lengthOfString = string.length();
        System.out.printf("Length = %d %n", lengthOfString);
        if(string.isEmpty()){
            System.out.println("The string is Empty");
            return;
        }
        if (string.isBlank()){
            System.out.println("The string is blank");
        }
        System.out.printf("First char = %c %n", string.charAt(0));

        System.out.printf("Last char = %c %n", string.charAt(lengthOfString -1));
        System.out.println("_ _ _ _");
    }
}
