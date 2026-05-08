package example.Compulsory;



import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.stream.IntStream;

/*
 Create a Maven project.
 Create an object-oriented model of the problem.
 Streets have names and lengths, intersections have names.
 A street joins two intersections.
 Create a simple example of the problem with 10 intersections.
 Use streams in order to easily create the intersections.
 Create a list of streets, using LinkedList implementation
 and sort it by the length, using a comparator expressed as a
 lambda-expression or method reference.
 Make sure all the objects are comparable.
 Create a set of intersections, using a HashSet implementation.
  Verify the property that a Set does not contain duplicates.
 */
public class Main {
    static void main() {

        Intersection[] intersections = IntStream.range(0, 9)
                .mapToObj(i-> new Intersection("I" + i))
                .toArray(Intersection[]::new);
        System.out.println("Intersections:");
        Arrays.stream(intersections).forEach(System.out::println);

        LinkedList<Street> streets = new LinkedList<>();

        streets.add(new Street("S1", 5, intersections[0], intersections[1]));
        streets.add(new Street("S2", 3, intersections[1], intersections[2]));
        streets.add(new Street("S3", 7, intersections[2], intersections[3]));
        streets.add(new Street("S4", 2, intersections[3], intersections[4]));
        streets.add(new Street("S5", 6, intersections[4], intersections[5]));

        HashSet<Intersection> intersectionSet = new HashSet<>();

        intersectionSet.add(intersections[0]);
        intersectionSet.add(intersections[1]);
        intersectionSet.add(intersections[0]);

        System.out.println("\nSet of intersections:");
        intersectionSet.forEach(System.out::println);
    }
}

