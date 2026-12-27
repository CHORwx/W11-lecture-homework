package q2;

public class Q2 {
    public static void main(String[] args) {
        WeekendParcel light = new WeekendParcel(0.5);
        WeekendParcel heavy = new WeekendParcel(2.0);
        System.out.println("0.5 kg weekend fee: RM" + light.fee());
        System.out.println("2.0 kg weekend fee: RM" + heavy.fee());
    }
}
