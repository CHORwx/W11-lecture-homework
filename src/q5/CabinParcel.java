package q5;

public class CabinParcel extends Parcel {
    private static final double LIMIT_KG = 7.0;

    public CabinParcel(String id, double weightKg) {
        super(id, weightKg);
    }

    public boolean allowed() {
        return this.weightKg <= LIMIT_KG;
    }
}
