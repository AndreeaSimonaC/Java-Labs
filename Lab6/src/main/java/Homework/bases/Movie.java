package Homework.bases;
import java.util.List;

public class Movie {
    private int id;
    private String title;
    private int duration;
    private double score;
    private Genre genre;
    private List<Actor> actors;

    public Movie(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }

    public void setGenre(Genre genre) { this.genre = genre; }
    public void setActors(List<Actor> actors) { this.actors = actors; }
}