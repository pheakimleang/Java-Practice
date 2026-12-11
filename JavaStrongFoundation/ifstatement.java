package JavaStrongFoundation;

public class ifstatement {
    public static void main(String[] args) {
        boolean gameOver = true;
        int score = 5000;
        int levelCompleted = 5;
        int bonus = 100;
        int finalScore = score;
        if (gameOver){
            finalScore += (levelCompleted * bonus);
            System.out.println("Your final score " + finalScore);
        }

        boolean gameOver0 = true;
        int score0 = 10000;
        int levelCompleted0 = 8;
        int bonus0 = 200;
        int finalScore0 = score0;
        if (gameOver0){
            finalScore0 += (levelCompleted0*bonus0);
            System.out.println("Your final score: " + finalScore0);
        }
    }
}
