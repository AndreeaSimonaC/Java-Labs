package Homework.client;
import Homework.bases.Movie;
import Homework.bases.Genre;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.Arrays;
import java.util.List;

/**
 * Client application that consumes the Movie REST API.
 * client sends http requests to api get/post/put/patch/delete
 * receives responses
 */
public class RestClient {

    //URL for the API, port 8080
    private static final String BASE_URL = "http://localhost:8080/movies";

    public static void main(String[] args) {
        //Create objects that does the HTTP requests
        RestTemplate restTemplate = new RestTemplate();
        //Sends GET /movies, receives a HTTP respons, body of array is Movie
        ResponseEntity<Movie[]> response = restTemplate.getForEntity(BASE_URL, Movie[].class);
        //Transform array to List
        List<Movie> movies = Arrays.asList(response.getBody());
        System.out.println("Movies:");
        //Print all movies titles
        movies.forEach(m -> System.out.println(m.getTitle()));

        //Create a new Movie, set title, duration, score
        Movie newMovie = new Movie();
        newMovie.setTitle("Inception");
        newMovie.setDuration(148);
        newMovie.setScore(8.8);
        //Create a new genre, set name, genre
        Genre genre = new Genre();
        genre.setName("Sci-Fi");
        newMovie.setGenre(genre);
        //Tells the server it sends JSON
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        //header and body of request
        HttpEntity<Movie> request = new HttpEntity<>(newMovie, headers);
        //sends POST /movies, receives ID of the created movie
        Integer newId = restTemplate.postForObject(BASE_URL, request, Integer.class);
        System.out.println("Created movie ID: " + newId);
        //Modifying the newMovie object
        newMovie.setTitle("Inception Updated");
        //sens PUT /movies/{id}
        restTemplate.put(BASE_URL + "/" + newId, newMovie);
        System.out.println("Movie updated");

        // sends PATCH: if null doesnt send body, if Void.class doesnt wait for answer
        String patchUrl = BASE_URL + "/" + newId + "/score?score=9.5";
        restTemplate.patchForObject(patchUrl, null, Void.class);
        System.out.println("Score updated");
        // sens DELETE /movies/{id}
        restTemplate.delete(BASE_URL + "/" + newId);
        System.out.println("Movie deleted");
    }
}