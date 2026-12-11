package Polymorphism;

public class NextMain {
    static void main() {
        var airplane = Movie.getMovie("C", "AriPlane");
        airplane.watchMovie();

        var plane = new Comedy("Ariplane");
        plane.watchMovie();

        Object unknownObject = Movie.getMovie("S", "StarWar");
        if (unknownObject.getClass().getSimpleName() == "Comedy"){
            Comedy c = (Comedy) unknownObject;
            c.watchMovie();
        } else if (unknownObject instanceof Adventure) {
            ((Adventure) unknownObject).watchMovie();
        } else if (unknownObject instanceof ScienceFiction syfy) {
            syfy.watchScienceFiction();
            syfy.watchMovie();
        }


    }
}
