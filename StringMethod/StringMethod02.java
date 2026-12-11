package StringMethod;

public class StringMethod02 {
    public static void main(String[] args){
        //.indexOf
        String birthDate = "25/11/1982";
        int startingIndex = birthDate.indexOf("1982");
        System.out.println("startingIndex = " + startingIndex);
        System.out.println("Birth year = " + birthDate.substring(startingIndex));
        System.out.println("_ _ _ _");

        //.substring
        String name = "Phea Kimleang";
        int startIndexName = name.indexOf("leang");
        System.out.println("starting index of name : " + startIndexName);
        System.out.println("Short name : " + name.substring(8));
        System.out.println("Month = " + birthDate.substring(3,5));
        System.out.println("_ _ _ _");

        //.join
        String newDate = String.join("/", "25", "11", "1982");
        System.out.println("newDate = " + newDate);
        String newName = String.join("_", "Phea", "Kim", "Leang");
        System.out.println("newName : " + newName);
        System.out.println("_ _ _ _");

        //.concat
        newDate = "25" + "/" + "11" + "/" + "1982";
        System.out.println("newDate = " + newDate);
        newDate = "25".concat("/").concat("11").concat("/")
                .concat("1982");
        System.out.println("newDate concat = " + newDate);
        System.out.println("_ _ _ _");

        //.replace
        System.out.println(newDate.replace("/", "_"));
        System.out.println(newDate.replace("2", "00"));
        System.out.println("_ _ _ _");

        //.replaceFirst
        System.out.println(newDate.replaceFirst("/", "-"));
        System.out.println(newDate.replaceAll("/", "---"));
        System.out.println("_ _ _ _");

        //.repeat
        System.out.println("ABC\n".repeat(3));
        System.out.println(" (-,-) ".repeat(20));
        System.out.println("_ _ _ _");

        //.indent
        System.out.println("WHAT_DA_HELL\n".repeat(5).indent(20));
        System.out.println("     WHAT_DA_HELL.V2\n".repeat(3).indent(-4));
        System.out.println(" :3 ".repeat(30));
        System.out.println("_ _ _ _");
        System.out.println("Something".indent(30));
        System.out.println("_".repeat(100));


    }
}
