package week3workshop;

public class Main {
    public static void main(String[] args) {
        int[] scores = {5, 6, 7};

        // ---- Tasks 1-2: encapsulation and validation ----
        System.out.println("=== Encapsulation & Validation ===");
        AayushCompetitor c1 = new BeginnerCompetitor(1, new Name("Aayush", "Ghimire"), "Nepal", scores);
        System.out.println(c1);
        c1.setCountry("India");              // allowed update
        c1.setLevel("Expert");               // rejected by validation
        System.out.println(c1);

        try {
            new BeginnerCompetitor(-5, new Name("Bad", "ID"), "Nepal", scores);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // ---- Task 3: immutable Name ----
        System.out.println("\n=== Immutable Name ===");
        Name n = new Name("Aayush", "Ghimire");
        // n.firstName = "Sita";   // compile error: private access
        Name changed = new Name("Sita", "Rai");
        System.out.println("Original: " + n);
        System.out.println("New one : " + changed);

        // ---- Tasks 4-5: polymorphism and overloading ----
        System.out.println("\n=== Polymorphism & Overloading ===");
        AayushCompetitor[] list = {
            new BeginnerCompetitor(1, new Name("Aayush", "Ghimire"), "Nepal", scores),
            new IntermediateCompetitor(2, new Name("John", "Smith"), "UK", scores),
            new AdvancedCompetitor(3, new Name("Maria", "Lopez"), "Spain", scores)
        };
        for (AayushCompetitor c : list) {
            System.out.println(c.getName() + " (" + c.getLevel() + ")");
            System.out.println("  Overridden score : " + c.getOverallScore());
            System.out.println("  Average          : " + c.getOverallScore(c.getScores()));
            System.out.println("  Weighted average : " + c.getOverallScore(c.getScores(), c.getLevel()));
        }

        // ---- Task 6: final competitorID ----
        System.out.println("\n=== Final competitorID ===");
        // c1.competitorID = 99;     // compile error: private access
        // c1.setCompetitorID(99);   // compile error: method does not exist
        System.out.println("ID stays: " + c1.getCompetitorID());

        // ---- Task 7: final method ----
        System.out.println("\n=== Final method ===");
        SpecialRules r = new SpecialRules();
        r.displayRules();
        r.displaySpecialNote();
    }
}
