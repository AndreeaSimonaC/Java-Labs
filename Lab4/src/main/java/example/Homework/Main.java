package example.Homework;
import com.github.javafaker.Faker;
import java.util.*;
import java.util.stream.IntStream;

public class Main {

    public static void main(String[] args) {

        Faker faker = new Faker();
        //Creating intersection using Stream: creates a stream of numbers
        Intersection[] intersections = IntStream.rangeClosed(1,10)
                //transform each number in an Intersection object
                .mapToObj(i -> new Intersection(faker.address().streetName()))
                //transform the stream into an array
                .toArray(Intersection[]::new);
        //Create a set of intersections, transform array to list (no duplicates)
        Set<Intersection> intersectionSet = new HashSet<>(Arrays.asList(intersections));
        //Using linkedlist for list of streets
        List<Street> streets = new LinkedList<>();
        //random intersections and costs
        Random rand = new Random();
        //generate 15 streets
        for(int i=0;i<15;i++){
            //pick 2 random intersections
            Intersection a = intersections[rand.nextInt(10)];
            Intersection b = intersections[rand.nextInt(10)];
            //intersections must be different
            //create the streets
            if(a!=b){streets.add(new Street(faker.address().streetName(), rand.nextInt(10)+1, a,b));}
        }
        //Creating the city
        City city = new City(intersectionSet, streets);

        System.out.println("All streets:");
        //for each street in Streets, we print the street
        streets.forEach(System.out::println);
        //filter for cost of street
        System.out.println("\nStreets longer than 5:");
        // transform streets into a streem and filter cost > 5 and prints them
        streets.stream().filter(s -> s.getLength() > 5).forEach(System.out::println);

        System.out.println("\nMinimum cost network:");
        //compute MST: calls Kruskal and returns MST
        MST sol = MSTCompute.minimumSolution(city);
        System.out.println(sol);
    }
}