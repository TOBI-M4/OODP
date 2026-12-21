package week3workshop;

public class IntermediateCompetitor extends AayushCompetitor {

    public IntermediateCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Intermediate", country, scores);
    }

    @Override
    public int getOverallScore() {
        int total = 0;
        for (int s : getScores()) {
            total += s;
        }
        return total * 2;
    }
}