package JavaStrongFoundation;

import Tool.Toolbox;

public class HowPakageAndImportWork {
    public static void main (String[]args) {
        Toolbox myTool = new Toolbox();
        String name = "Reiy";
        int studentScore = 90;
        String studentGrade = myTool.findGrade(studentScore);
        System.out.println("Name: " + name + " Score: " + studentScore + " Grade: " + studentGrade);
    }
}