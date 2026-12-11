package JavaStrongFoundation;

public class Method {
    public static void main(String[] args) {
        //test 1
        boolean gameOver = true;
        int score = 800;
        int levelCompleted = 5;
        int bonus = 100;
        int highScore = calculateScore02(gameOver, score, levelCompleted, bonus);
        System.out.println("The highScore is: " + highScore);
        //test 2
        int score2 = 10000;
        int levelCompleted2 = 8;
        int bonus2 = 200;
        calculateScore(gameOver, score2, levelCompleted2, bonus2);
//        calculateScore(true,800,5, 100);
//        calculateScore(true,2000,8, 200);
    }
    //void method that return noting
    public static void calculateScore(boolean gameOver, int score, int levelComplted,int bonus) {
        if (gameOver) {
            int finalScore = score;
            finalScore += (levelComplted * bonus);
            System.out.println("Your final score method: " + finalScore);
        }
    }
    //method that return as any data type i want
        public static int calculateScore02(boolean gameOver, int score, int levelComplted,int bonus){
                int finalScore = score;
            if (gameOver) {
                finalScore += (levelComplted * bonus);
            }
            return finalScore;
    }
    public static int testingBorrowClass (int num1,int num2,int num3){
        int result = 0;
        result = (num1 * 3 ) + (num2 * 6) + (num3 +100);
        return result;
    }

}

