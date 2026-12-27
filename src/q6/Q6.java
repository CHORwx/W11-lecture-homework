package q6;

public class Q6 {
    public static void main(String[] args) {
        Card card = new Card("L7");
        StudentCard studentCard = new StudentCard("L7");
        System.out.println("card == studentCard: " + (card == studentCard));
        System.out.println("card.equals(studentCard): " + card.equals(studentCard));
        System.out.println("studentCard.equals(card): " + studentCard.equals(card));
        System.out.println("hash codes equal: " + (card.hashCode() == studentCard.hashCode())
                + " (" + card.hashCode() + " vs " + studentCard.hashCode() + ")");

        Card other = new Card("L8");
        System.out.println("card.equals(other): " + card.equals(other));
        System.out.println("card.equals(null): " + card.equals(null));
    }
}

// getClass()-based equality requires both objects to have the exact same runtime class, so a Card("L7") and a StudentCard("L7") would compare as unequal — even though the task says they're the same library card and must be equal. Using instanceof Card instead compares by ID, which works across subclasses and is why the test prints true in both directions.