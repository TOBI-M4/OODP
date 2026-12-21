package week3workshop;

import java.util.ArrayList;

public class week3workshop {

    public static void main(String[] args) {
        task9();
        task10();
        task11();
        task12();
        task13();
        task14();
    }

   
    static void task9() {
        System.out.println("=== Task 9: Upcasting ===");
        Competitor c = new ArcheryCompetitor(1, "Aayush Ghimire", "Nepal", 8, 3);

        System.out.println("Score: " + c.getOverallScore());   

      
        
    }

    
    static void task10() {
        System.out.println("\n=== Task 10: ArrayList of Competitors ===");
        Competitor a = new ArcheryCompetitor(1, "Aayush Ghimire", "Nepal", 8, 3);
        Competitor e = new EsportsCompetitor(2, "John Smith", "UK", "Valorant", 4);
        Competitor s = new ShootingCompetitor(3, "Maria Lopez", "Spain", 9, 10);

        ArrayList<Competitor> list = new ArrayList<>();
        list.add(a);
        list.add(e);
        list.add(s);

        for (Competitor c : list) {
            System.out.println(c.getFullDetails());
        }
    }

    // Task 11: downcasting your existing AdvancedCompetitor (child of AayushCompetitor)
    static void task11() {
        System.out.println("\n=== Task 11: Downcasting ===");
        int[] scores = {5, 6, 7};
        AayushCompetitor c = new AdvancedCompetitor(4, new Name("Ravi", "Sharma"), "India", scores);

        // c.extraTraining();                      // COMPILATION ERROR
        ((AdvancedCompetitor) c).extraTraining();  // works after downcast
    }

    // Task 12: instanceof with a mixed list
    static void task12() {
        System.out.println("\n=== Task 12: instanceof on a list ===");
        ArrayList<Competitor> list = new ArrayList<>();
        list.add(new ArcheryCompetitor(1, "Aayush Ghimire", "Nepal", 8, 3));
        list.add(new EsportsCompetitor(2, "John Smith", "UK", "Valorant", 4));
        list.add(new ShootingCompetitor(3, "Maria Lopez", "Spain", 9, 10));

        for (Competitor c : list) {
            if (c instanceof ArcheryCompetitor) {
                ArcheryCompetitor a = (ArcheryCompetitor) c;
                System.out.println(a.getName() + " -> bullseyes: " + a.getBullseyes());
            } else if (c instanceof EsportsCompetitor) {
                EsportsCompetitor e = (EsportsCompetitor) c;
                System.out.println(e.getName() + " -> game: " + e.getGamePlayed());
            } else if (c instanceof ShootingCompetitor) {
                ShootingCompetitor s = (ShootingCompetitor) c;
                System.out.println(s.getName() + " -> accuracy: " + s.getAccuracy() + "%");
            }
        }
    }

   
    static void task13() {
        System.out.println("\n=== Task 13: Safe downcast ===");
        Competitor c = new EsportsCompetitor(2, "John Smith", "UK", "Valorant", 4);  // upcast

        if (c instanceof EsportsCompetitor) {
            EsportsCompetitor e = (EsportsCompetitor) c;
            System.out.println("Game played: " + e.getGamePlayed());
        } else {
            System.out.println("Not an EsportsCompetitor.");
        }
    }

   
    static void task14() {
        System.out.println("\n=== Task 14: ClassCastException ===");
        Competitor c = new ArcheryCompetitor(1, "Aayush Ghimire", "Nepal", 8, 3);

        try {
            EsportsCompetitor e = (EsportsCompetitor) c;   
            System.out.println(e.getGamePlayed());
        } catch (ClassCastException ex) {
            System.out.println("Caught ClassCastException: an ArcheryCompetitor "
                    + "cannot be cast to EsportsCompetitor.");
            System.out.println("Details: " + ex.getMessage());
        }

        if (c instanceof EsportsCompetitor) {
            System.out.println("Safe to downcast.");
        } else {
            System.out.println("instanceof check: not an EsportsCompetitor, cast skipped.");
        }
    }
}
