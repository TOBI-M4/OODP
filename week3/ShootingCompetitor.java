package week3workshop;

public class ShootingCompetitor extends Competitor {
    private int targetsHit;
    private int shotsFired;

    public ShootingCompetitor(int id, String name, String country, int targetsHit, int shotsFired) {
        super(id, name, country);
        this.targetsHit = targetsHit;
        this.shotsFired = shotsFired;
    }

    @Override
    public int getOverallScore() {
        return targetsHit * 10;
    }

    public double getAccuracy() {
        return targetsHit * 100.0 / shotsFired;
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + " | Shooting | Accuracy: " + getAccuracy() + "%";
    }
}