package Challenge;

public class CarpetCostCalculator {
    public static void main(String[] args) {
        Carpet carpet = new Carpet(3.5);
        Floor floor = new Floor(2.75, 4.0);
        Calculator calculator = new Calculator(floor, carpet);
        System.out.println("total= " + calculator.getTotalCost());
        carpet = new Carpet(1.5);
        floor = new Floor(5.4, 4.5);
        calculator = new Calculator(floor, carpet);
        System.out.println("total= " + calculator.getTotalCost());
    }

    public static class Floor {
        private double width;
        private double length;
        public Floor(double width, double length) {
            setWidth(width);
            setLength(length);
        }
        public double getWidth() {
            return width;
        }
        public void setWidth(double width) {
            this.width = width < 0 ? 0 : width;
        }
        public double getLength() {
            return length;
        }
        public void setLength(double length) {
            this.length = length < 0 ? 0 : length;
        }
        public double getArea() {
            return width * length;
        }
    }

    public static class Carpet {
        private double cost;

        public Carpet(double cost) {
            setCost(cost);
        }

        public double getCost() {
            return cost;
        }

        public void setCost(double cost) {
            this.cost = cost < 0 ? 0 : cost;
        }
    }

    public static class Calculator {
        private Floor floor;
        private Carpet carpet;
        public Calculator(Floor floor, Carpet carpet) {
            this.floor = floor;
            this.carpet = carpet;
        }
        public double getTotalCost() {
            return carpet.getCost() * floor.getArea();
        }
    }
}