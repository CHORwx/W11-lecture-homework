package q5;

public class Parcel {
    protected double weightKg;

    private String id;

    private String auditNote() {
        return "internal audit note";
    }

    public Parcel(String id, double weightKg) {
        this.id = id;
        this.weightKg = weightKg;
    }

    public String getId() {
        return id;
    }
}
