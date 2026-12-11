package Tool;

public class Toolbox {
    public static void greeting(){
        System.out.println("hello! this is toolbox pakage!");
    }
    public static String findGrade (int score) {
        if (score >= 90 && score <= 100) return "A";
        else if (score >= 80 && score <= 89) return "B";
        else if (score >= 70 && score <= 79) return "C";
        else if (score >= 60 && score <= 69) return "D";
        else return "F";
    }
}