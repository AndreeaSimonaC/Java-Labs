package server;

public class Player {

    private String name;
    private int score;
    private long totalResponseTime;

    public Player(String name) {
        this.name = name;
        this.score = 0;
        this.totalResponseTime = 0;
    }

    public String getName() { return name; }

    public int getScore() {  return score; }

    public long getTotalResponseTime() { return totalResponseTime; }

    public void addPoint() { score++; }

    public void addResponseTime(long time) { totalResponseTime += time; }

    @Override
    public String toString() { return name +  " | Score: " + score + " | Total Time: " + totalResponseTime + " ms"; }
}