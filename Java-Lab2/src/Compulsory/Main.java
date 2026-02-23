package Compulsory;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Location locationOne = new Location("Greece", "Country", 21.82, 39.07);
        System.out.println(locationOne);
        Location locationTwo = new Location("Spain", "Country", 3.77, 40.46);
        System.out.println(locationTwo);
        Road roadOne = new Road("Main Road", 500, 130.0F);
        System.out.println(roadOne);
        Road roadTwo = new Road("Adjacent Road", 400, 200.0F);
        System.out.println(roadTwo);
    }
}