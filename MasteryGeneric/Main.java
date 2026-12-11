package MasteryGeneric;

interface Player{

}

record BaseBallPlayer(String name, String position) implements Player{

}

record FootballPlayer(String name, String position) implements Player{

}

public class Main {
    public static void main(String[] args){
        BaseBallTeam sv201 = new BaseBallTeam("the engineer");
        BaseBallTeam sv301 = new BaseBallTeam("the photographer");

        sv201.addTeamMember(new BaseBallPlayer("reiy", "TL"));
        sv201.addTeamMember(new BaseBallPlayer("leng", "TL"));
        scoreResult(sv201, 97, sv301, 95);
        //
        System.out.println("-".repeat(30));

        SportTeam sv20 = new SportTeam("the engineer");
        SportTeam sv30 = new SportTeam("the photographer");
        scoreResult(sv20, 97, sv30, 95);

        //

        SportTeam sv202 = new SportTeam("the engineer");
        SportTeam sv302 = new SportTeam("the photographer");
        scoreResult(sv202, 97, sv302, 95);

        sv20.addTeamMember(new FootballPlayer("leng", "TL"));
        sv20.listTeamMembers();
        //
        System.out.println("-".repeat(30));

        //Testing

        Team tfc1 = new Team("tachyon football club");
        Team<FootballPlayer> tfc = new Team<FootballPlayer>("tachyon football club");
        //when the class type is not specify for FootBallPlayer or BaseBallPlayer
        //both type of player can add it mixed up (we don't want that)
        tfc1.addTeamMember(new FootballPlayer("nana", "center"));
        tfc1.addTeamMember(new BaseBallPlayer("nene", "right wing"));
        //
        tfc.addTeamMember(new FootballPlayer("reiy tachnology", "TL"));
        //now when the generic class is for Team<FootBallPlayer>
        //BaseBallPlayer can no longer add
//        tfc.addTeamMember(new BaseBallPlayer("bart", "right wing"));

        tfc.listTeamMembers();

        Team<String> adelaide = new Team<>("Adelaide Storm");
        adelaide.addTeamMember("N Robert");
        adelaide.listTeamMembers();

        var canberra = new Team<String>("Canberra Heat");
        canberra.addTeamMember("B Black");
        canberra.listTeamMembers();
        scoreResult(canberra, 0, adelaide, 1);

        Team<Integer> melbourneVB = new Team<>("Melbourne Vipers");


    }

    public static void scoreResult(BaseBallTeam team1, int t1_score,
                                   BaseBallTeam team2, int t2_score){
        String message = team1.setScore(t1_score, t2_score);
        team2.setScore(t2_score, t1_score);
        System.out.printf("%s %s %s %n", team1, message, team2);
    }

    public static void scoreResult(SportTeam team1, int t1_score,
                                   SportTeam team2, int t2_score){
        String message = team1.setScore(t1_score, t2_score);
        team2.setScore(t2_score, t1_score);
        System.out.printf("%s %s %s %n", team1, message, team2);
    }

    //generic class use here so both BaseBallPlayer and FootBallPlayer
    //can use this method
    public static void scoreResult(Team team1, int t1_score,
                                   Team team2, int t2_score){
        String message = team1.setScore(t1_score, t2_score);
        team2.setScore(t2_score, t1_score);
        System.out.printf("%s %s %s %n", team1, message, team2);
    }
}
