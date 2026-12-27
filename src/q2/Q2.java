package q2;

public class Q2 {
    public static void main(String[] args) {
        WeekendParcel light = new WeekendParcel(0.5);
        WeekendParcel heavy = new WeekendParcel(2.0);
        System.out.println("0.5 kg weekend fee: RM" + light.fee());
        System.out.println("2.0 kg weekend fee: RM" + heavy.fee());
    }
}

// the line that lets the new price reach the subclass is return super.fee() + WEEKEND_CHARGE; in WeekendParcel.fee(). Because the subclass calls super.fee() instead of recalculating the price itself, any change to BASE_FEE in Parcel flows straight through to WeekendParcel's total — that's why switching 6 to 7 changed both printed fees without touching WeekendParcel.java. Had the subclass duplicated the weight × price calculation, it would have kept using the stale RM6 and the totals would be wrong