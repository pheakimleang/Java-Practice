package MasteryGeneric.BasicSyntax;

public class Main {
    public static void main(String[]args){
        //specify the type to Integer
        Test<Integer> intObj = new Test<Integer>(20);
        System.out.println(intObj.getObject());

        //specify the type to String
        Test<String> strObj = new Test<String>("phea kimleang");
        System.out.println(strObj.getObject());

        //Run Result Expected
        //20
        //phea kimleang
    }
}
