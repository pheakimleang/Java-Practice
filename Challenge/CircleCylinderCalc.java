package Challenge;

public class CircleCylinderCalc {
    public static void main(String[] args){
        //circle
        Circle circle = new Circle(3.75);
        System.out.println("circle.radius = " + circle.getRadius());
        System.out.println("circle.area= " + circle.getArea());

        //cylinder
        Cylinder cylinder = new Cylinder(7.25, 5.55);
        System.out.println("cylinder.radius = " + cylinder.getRadius());
        System.out.println("cylinder.height = " + cylinder.getHeight());
        System.out.println("cylinder.area = " + cylinder.getArea());
        System.out.println("cylinder.volumn = " + cylinder.getVolume());
    }
    public static class Circle{
        private double radius;

        Circle (double radius){
            this.radius = radius < 0 ? 0 : radius;
        }

        Circle(){};

        double getRadius(){
            return radius;
        }

        double getArea(){
            return (radius * radius * Math.PI);
        }
    }
    public static class Cylinder extends Circle{
        private double height;

        Cylinder(){};

        Cylinder(double height, double radius){
            super(radius);
            this.height = height < 0 ? 0 : height;
        }
        double getHeight(){
            return height;
        }

        double getVolume(){
            return getArea() * height;
        }
    }
}
