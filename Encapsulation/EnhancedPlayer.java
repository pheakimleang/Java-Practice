package Encapsulation;

public class EnhancedPlayer {
    private String fullname;
    private int healthPercentage;
    private String weapon;

    public EnhancedPlayer(String fullname){
        this(fullname, 100, "Sword");
    }

    public EnhancedPlayer(String fullname, int health, String weapon){
        this.fullname = fullname;
        this.healthPercentage = health <= 0 ? 1 : (health > 100 ? 100 : health);
        this.weapon = weapon;
    }

    public void loseHealth(int demage){
        healthPercentage = healthPercentage - demage;
        if (healthPercentage <= 0){
            System.out.println("Player knocked out of game");
        }
    }

    public int healthRemaining(){
        return healthPercentage;
    }

    public void restoreHealth(int extraHealth) {
        healthPercentage = healthPercentage + extraHealth;
        if (healthPercentage > 100) {
            System.out.println("Player restored to 100%");
            healthPercentage = 100;
        }
    }
}
