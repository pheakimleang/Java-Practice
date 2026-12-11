package JavaStrongFoundation;

public class InterfaceWork {
    public static void main(String[]args) {
    }
    public static class cat implements Animal{
        public void eat(){
            System.out.println("Cat eat fish");
        }
        public void travel(){
            System.out.println("cat run really fast");
        }
    }
    public static class FootBall implements Football{
        @Override
        public void homeTeamScored(int points){
            System.out.println("your team scored: " + points);
        }
        @Override
        public void setVisitingTeam(int points) {

        }

        @Override
        public void setHomeTeam(String name) {

        }

        @Override
        public void setVisitingTeam(String name) {

        }
    }
    public static interface Animal{
        public void eat();
        public void travel();
    } ;
    public interface Sports {
        public void setHomeTeam(String name);
        public void setVisitingTeam(String name);
    }
    public interface Football extends Sports{
        public void homeTeamScored(int points);
        public void setVisitingTeam(int points);
    }
    public interface Hockey extends Sports{
        public void homeGoalScored();
        public void visitingGoalScored();
        public void endOfPeriod(int period);
    }
}
