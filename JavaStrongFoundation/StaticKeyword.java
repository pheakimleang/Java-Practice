package JavaStrongFoundation;

public class StaticKeyword {
    public static void main (String[]args) {
        Friend friend1 = new Friend("reiy");
        Friend friend2 = new Friend("kea");
        Friend friend3 = new Friend("hong");
        Friend friend4 = new Friend("rith");
        System.out.println(friend1.name);
        System.out.println(friend2.name);
        System.out.println(friend3.name);
        System.out.println(friend4.name);
        System.out.println(Friend.numOfFriend);
    }
    public static class Friend {
        static int numOfFriend;
        String name;
        Friend(String name){
            this.name = name;
            numOfFriend++;
        }
    }
}
