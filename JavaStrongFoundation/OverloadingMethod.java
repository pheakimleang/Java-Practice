package JavaStrongFoundation;

public class OverloadingMethod {
    public static void main(String[] args) {
        System.out.println("New score is === " + calculateScore("Tim" , 50));
        System.out.println("new score is === " + calculateScore(10));

        System.out.println(bakePizza("flat bread"));
    }
    public static int calculateScore(String playerName,  int score){
        System.out.println("Player " + playerName + " scored " + score + " points");
        return score * 1000;
    }
    public static int calculateScore(int score){
        return calculateScore("anonymous", score);
    }
    public static int calculateScore(){
        System.out.println("No player name, no player score.");
        return 0;
    }

    public static String bakePizza(String bread){
      return bakePizza(bread," pepperonis");
    };
    public static String bakePizza(String bread, String topping){
        return bread + " Pizza" + topping;
    };




}
