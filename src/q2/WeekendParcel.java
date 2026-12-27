package q2;

public class WeekendParcel extends Parcel {
    private static final int WEEKEND_CHARGE = 5;

    public WeekendParcel(double weight) {
        super(weight);
    }

    @Override
    public double fee() {
        return super.fee() + WEEKEND_CHARGE;
    }
}
