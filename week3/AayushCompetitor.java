package week3workshop;

public class AayushCompetitor {
    private final int competitorID;      // final: set once in constructor
    private Name name;
    private String level;
    private String country;
    private int[] scores;

    public AayushCompetitor(int id, Name name, String level, String country, int[] scores) {
        if (id < 0) {
            throw new IllegalArgumentException("ID cannot be negative.");
        }
        this.competitorID = id;
        this.name = name;
        setLevel(level);
        this.country = country;
        this.scores = scores;
    }

    // Getters
    public int getCompetitorID() { return competitorID; }
    public Name getName()        { return name; }
    public String getLevel()     { return level; }
    public String getCountry()   { return country; }
    public int[] getScores()     { return scores; }

    // Setters (no setter for competitorID because it is final)
    public void setName(Name name)         { this.name = name; }
    public void setCountry(String country) { this.country = country; }
    public void setScores(int[] scores)    { this.scores = scores; }

    public void setLevel(String level) {
        if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
            this.level = level;
        } else {
            System.out.println("Error: Level must be Beginner, Intermediate or Advanced.");
        }
    }

    // Overridden by subclasses
    public int getOverallScore() {
        return 0;
    }

    // Overload: average of scores
    public double getOverallScore(int[] scores) {
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        return (double) total / scores.length;
    }

    // Overload: weighted average (weight depends on level)
    public double getOverallScore(int[] scores, String level) {
        double weight;
        if (level.equals("Beginner")) {
            weight = 1.0;
        } else if (level.equals("Intermediate")) {
            weight = 1.5;
        } else {
            weight = 2.0;
        }
        return getOverallScore(scores) * weight;
    }

    @Override
    public String toString() {
        return competitorID + " | " + name + " | " + level + " | " + country
                + " | Score: " + getOverallScore();
    }
}