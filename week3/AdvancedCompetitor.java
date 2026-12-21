package week3workshop;

public class AdvancedCompetitor extends AayushCompetitor {

    public AdvancedCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    // Overrides the parent method: total x 3 + 10 bonus
    @Override
    public int getOverallScore() {
        int total = 0;
        for (int s : getScores()) {
            total += s;
        }
        return total * 3 + 10;
    }

    // Child-specific method (used in tasks 8 and 11)
    public void extraTraining() {
        System.out.println(getName() + " is doing extra training sessions.");
    }

    // Child-specific method (used in the upcasting demo for task 8)
    public String getAdvancedBadge() {
        return "Gold Badge";
    }
}