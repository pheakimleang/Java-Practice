package Encapsulation;

public class Main {
    public static void main(String[]args){
//        Player player = new Player();
//        player.fullname = "Reiy";
//        player.health = 100;
//        player.weapon = "Katana";
//
//        int demage = 20;
//        player.loseHealth(demage);
//        System.out.println("Remaining health = " + player.healthRemaining());
//
//        player.health = 200;
//        player.loseHealth(81);
//        System.out.println("Remaining health = " + player.healthRemaining());

        EnhancedPlayer player1 = new EnhancedPlayer("reiy");
        System.out.println("player1 Initial health is " + player1.healthRemaining());

        EnhancedPlayer player2 = new EnhancedPlayer("nana", 200, "Bow");
        System.out.println("player2 initial healt is " + player2.healthRemaining());
    }
}
