package q6;

public class Card {
    private final String id;

    public Card(String id) {
        if (id == null) {
            throw new IllegalArgumentException("ID must not be null");
        }
        this.id = id;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Card)) {
            return false;
        }
        return id.equals(((Card) obj).id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }
}
