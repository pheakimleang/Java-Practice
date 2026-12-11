package Challenge;

public class ConstructorOverloading {
    public static void main(String[]args) {
        Customer reiy = new Customer("reiy", 2000 , "reiy13@gmail.com");
        reiy.printResult();
    }
    public static class Customer {
        private String name;
        private int creditLimit;
        private String email;

        public Customer(){
            this("Nobody","nobody@nowhere.com");
        }

        public Customer(String name, String email){
            this(name, 1000, email);
        }

        public Customer(String name,int credit,String email){
            this.name = name;
            this.creditLimit = credit;
            this.email = email;
        }

        public int getCreditLimit() {
            return creditLimit;
        }

        public String getEmail() {
            return email;
        }

        public String getName() {
            return name;
        }
        public void printResult(){
            System.out.println(this.name + "," + this.creditLimit + "," + this.email);
        }
    }
}

