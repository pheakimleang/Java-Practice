package Challenge;

import java.util.Scanner;

public class Method {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        System.out.print("enter your name: ");
        String name = scanner.nextLine();
        System.out.print("enter your high Score: ");
        int highScore = scanner.nextInt();
        displayHighScorePosition(name,calculateHighScorePosition(highScore));
    }
    public static void displayHighScorePosition(String playerName, int playerPosition){
        System.out.println(playerName + " manage to get into position " + playerPosition + " on the high score list");
    }
    public static int calculateHighScorePosition(int playerScore){
        int result = 0;
        if (playerScore >= 1000){
            result = 1;
        } else if (playerScore >= 500 && playerScore < 1000) {
            result = 2;
        } else if (playerScore >= 100 && playerScore < 500) {
            result = 3;
        } else {
            result = 4;
        }
        return result;
    }
}
