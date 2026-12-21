package week3workshop;

public class BeginnerCompetitor extends AayushCompetitor {

    public BeginnerCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Beginner", country, scores);
    }

    @Override
    public int getOverallScore() {
        int total = 0;
        for (int s : getScores()) {
            total += s;
        }
        return total;
    }
}
