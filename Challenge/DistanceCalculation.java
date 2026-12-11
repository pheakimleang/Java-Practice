package Challenge;

public class DistanceCalculation {
    public static void main(String[] args) {
        Pointp first = new Pointp(6,5);//condition 1
        Pointp second = new Pointp(3,1);//condition 2
        Pointp third = new Pointp(2,3);//condition 2
        System.out.println("distance(0,0)= " + first.distance());
        System.out.println("");
        System.out.println("distance(second)= " + first.distance(second));
        System.out.println("");
        System.out.println("distance(4,2)= " + first.distance(4, 2));
        System.out.println("");
        Pointp point = new Pointp();
        System.out.println("distance()= " + point.distance());
        System.out.println(point.distance(6,5));
    }
    public static class Pointp{
        private int x;
        private int y;
        Pointp (){}
        Pointp (int x, int y){
            this.x = x;
            this.y = y;
        }
        public void setX(int x) {
            this.x = x;
        }
        public void setY(int y) {
            this.y = y;
        }
        public int getX() {
            return x;
        }
        public int getY() {
            return y;
        }

        public double distance(){
            return distance(0,0);
        }
        public double distance(Pointp value){
            return distance(value.x, value.y);
        }
        public double distance(int x, int y){
            int xDiff = this.x - x;
            int yDiff = this.y - y;
            return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
        }
    }
}