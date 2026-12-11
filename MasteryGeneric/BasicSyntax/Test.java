package MasteryGeneric.BasicSyntax;

// To create an instance of generic class
//BaseType <Type> obj = new BaseType <Type>()

public class Test<T> {

    //we normally use a field like this
    String name1;
    public static String name2;
    private String name3;

    //with generic field
    T name01;
    public T name02;
    private T name03;
    T object;

    //normal constructor
    public Test(T obj){
        this.object = obj;
    }

    //getMethod();
    public T getObject() { return this.object; }

    //Note Generic Field Can't Be Static
        //    static T name04;
    //REASON
//    Static fields belong to the class. Only one copy of a static variable
//    exists in memory, regardless of how many objects are created.
//    Generic types belong to the instance. When you instantiate a
//    generic class (e.g., Box<String> and Box<Integer>), each
//    instance specifies its own concrete type for T.


}
