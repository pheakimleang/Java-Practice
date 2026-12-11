package BedroomComposition;

public class Wall {
    private String direction;

    Wall(){};

    Wall(String direction){
        this.direction = direction;
    };

    public String getDirction(){
        return direction;
    }
}
