package week3workshop;

public class PolymorphismTest {
    public static void main(String[] args) {
        int[] scores = {5, 6, 7};   

      
        AayushCompetitor[] competitors = new AayushCompetitor[3];
        competitors[0] = new BeginnerCompetitor(1, new Name("Aayush", "Ghimire"), "Nepal", scores);
        competitors[1] = new IntermediateCompetitor(2, new Name("John", "Smith"), "UK", scores);
        competitors[2] = new AdvancedCompetitor(3, new Name("Maria", "Lopez"), "Spain", scores);

        
        for (AayushCompetitor c : competitors) {
            System.out.println(c);
        }
    }
}