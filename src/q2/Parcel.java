package q2;

public class Parcel {
    protected static final int BASE_FEE = 6; // RM per kg

    private double weight;

    public Parcel(double weight) {
        this.weight = weight;
    }

    public double fee() {
        return weight * BASE_FEE;
    }
}
