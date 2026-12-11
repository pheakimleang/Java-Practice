package WorkerInheritance;

public class Main {
    public static void main (String[]args){
        Employee ajoy = new Employee("ajoy", "11/11/2000", "01/01/2005");
        System.out.println(ajoy);
        System.out.println(ajoy.getAge());
        System.out.println(ajoy.collectPay());

        SalariedEmployee aCherm = new SalariedEmployee("aCherm", "11/11/1990", "11/11/1988", 35000);
        System.out.println(aCherm);
        System.out.println(aCherm.getAge());
        System.out.println("aCherm paycheck = $" + aCherm.collectPay());

        aCherm.retire();
        System.out.println("aCherm retire pension check = $" + aCherm.collectPay());

        HourlyEmployee mary = new HourlyEmployee("Mary", "05/05/2000", "03/03/1998", 15);
        System.out.println(mary);
        System.out.println("Mary paycheck = $" + mary.collectPay());
        System.out.println("mary holiday pay = $" + mary.getDoublePay());
        mary.terminate("12/12/2005");
        System.out.println("mary retired pension check = $" + mary);
    }
}
