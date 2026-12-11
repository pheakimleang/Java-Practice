package JavaStrongFoundation;

public class Class {
    public static void main(String[]args){
        class foo{
            String name = "My Name";
        }
        foo myFoo = new foo();
        System.out.println("myFoo output: " + myFoo);

        foo anotherFoo = myFoo;
        anotherFoo.name = "Kimleang";
        System.out.println("anotherFoo output: " + anotherFoo);
        System.out.println(anotherFoo.name);

        foo testingFoo = anotherFoo;
        System.out.println("testinFoo output: " + testingFoo);
        System.out.println(testingFoo.name);

//        foo notMyFoo = new foo();
//        System.out.println("notMyFoo output: " + notMyFoo);

    }
}

