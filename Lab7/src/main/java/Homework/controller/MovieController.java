package Homework.controller;
import Homework.bases.Movie;
import Homework.service.MovieService;

import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

/**
 * REST Controller for Movie resources.
 * Exposes CRUD operations via HTTP endpoints.
 */
//@ are spring annotations
//RestController: tells Spring this is a REST class: returns JSON
@RestController
//RequestMapping: prefix for all endpoints: all methods start with /movies
@RequestMapping("/movies")
public class MovieController {
    //Controller uses Service, doesnt interact directly with DB
    private final MovieService movieService;
    //Constructor Injection: creates MovieService, injects automatically
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    /**
     * GET - Retrieve and returns all movies list
     * Controller -> Services-> DAO->DB
     */
    @GetMapping
    public List<Movie> getAllMovies() throws SQLException {
        return movieService.getAllMovies();
    }

    /**
     * POST - gets a movie object, transforms into json and creates a new movie in bd
     */
    @PostMapping
    //requestbody = transform json in java object
    public int createMovie(@RequestBody Movie movie) throws SQLException {
        return movieService.createMovie(movie);
    }

    /**
     * PUT - Update entire movie
     */
    @PutMapping("/{id}")
    //PathVariable: extracts id from url
    public void updateMovie(@PathVariable int id, @RequestBody Movie movie) throws SQLException {
        movieService.updateMovie(id, movie);
    }

    /**
     * PATCH - Update only score
     */
    @PatchMapping("/{id}/score")
    //request param: extracts params from url
    public void updateScore(@PathVariable int id, @RequestParam double score) throws SQLException {
        movieService.updateScore(id, score);
    }

    /**
     * DELETE - Remove a movie from db
     */
    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable int id) throws SQLException {
        movieService.deleteMovie(id);
    }
}