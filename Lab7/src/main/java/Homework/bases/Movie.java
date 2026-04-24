package Homework.bases;
import java.util.List;

public class Movie {
    private int id;
    private String title;
    private int duration;
    private double score;
    private Genre genre;
    private List<Actor> actors;


    public Movie() {}

    public Movie(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    public List<Actor> getActors() { return actors; }
    public void setActors(List<Actor> actors) { this.actors = actors; }
}