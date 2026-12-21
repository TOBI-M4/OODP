package week3workshop;

public class ArcheryCompetitor extends Competitor {
    private int arrowsHit;
    private int bullseyes;

    public ArcheryCompetitor(int id, String name, String country, int arrowsHit, int bullseyes) {
        super(id, name, country);
        this.arrowsHit = arrowsHit;
        this.bullseyes = bullseyes;
    }

    @Override
    public int getOverallScore() {
        return arrowsHit * 10;
    }

    public int getBullseyes() {
        return bullseyes;
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + " | Archery | Bullseyes: " + bullseyes;
    }
}
