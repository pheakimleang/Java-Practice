package StringMethod;

public class StringBuilderAndMethod {
    public static void main(String[] args){
        String helloWorld = "Hello" + " World";
        helloWorld.concat(" and Goodbye");

        StringBuilder helloWorldBuilder = new StringBuilder( "Hello" + " World");
        helloWorldBuilder.append(" and Goodbye");

        printInformation(helloWorld);
        printInformation(helloWorldBuilder);

        StringBuilder emptyStart = new StringBuilder();
        emptyStart.append("a".repeat(57));

        StringBuilder emptyStart32 = new StringBuilder(32);
        emptyStart32.append("a".repeat(17));

        printInformation(emptyStart);
        printInformation(emptyStart32);

        //.deleteCharAt and .insert
        StringBuilder builderPlus = new StringBuilder( "Hello" + " World");
        builderPlus.append(" and Goodbye");

        System.out.println(builderPlus);
        builderPlus.deleteCharAt(16).insert(16,"T" +
                "");
        System.out.println(builderPlus);

        //.replace
        builderPlus.replace(16,17,"R");
        System.out.println(builderPlus);

        builderPlus.reverse().setLength(7);
        System.out.println(builderPlus);
    }
    static void printInformation(String string){
        System.out.println("string = " + string);
        System.out.println("Length = " + string.length());
        System.out.println("_ ".repeat(5));
    }
    static void printInformation(StringBuilder builder){
        System.out.println("StringBuilder = " + builder);
        System.out.println("Length = " + builder.length());
        System.out.println("Capacity = " + builder.capacity());
        System.out.println("_ ".repeat(5));
    }
}
