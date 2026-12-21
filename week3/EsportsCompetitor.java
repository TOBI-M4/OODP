package week3workshop;

public class EsportsCompetitor extends Competitor {
    private String gamePlayed;
    private int wins;

    public EsportsCompetitor(int id, String name, String country, String gamePlayed, int wins) {
        super(id, name, country);
        this.gamePlayed = gamePlayed;
        this.wins = wins;
    }

    @Override
    public int getOverallScore() {
        return wins * 100;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + " | Esports | Game: " + gamePlayed;
    }
}