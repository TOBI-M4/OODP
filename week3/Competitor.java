package week3workshop;

public class Competitor {
    private int id;
    private String name;
    private String country;

    public Competitor(int id, String name, String country) {
        this.id = id;
        this.name = name;
        this.country = country;
    }

    public int getId()         { return id; }
    public String getName()    { return name; }
    public String getCountry() { return country; }

    // Overridden by every subclass
    public int getOverallScore() {
        return 0;
    }

    public String getFullDetails() {
        return "ID: " + id + " | " + name + " | " + country
                + " | Score: " + getOverallScore();
    }
}