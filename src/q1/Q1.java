package q1;

public class Q1 {
    public static void main(String[] args) {
        HourlyEmployee aina = new HourlyEmployee("Aina", 12, 15);
        System.out.println("Name: " + aina.getName());
        System.out.println("Pay: RM" + aina.pay());

        HourlyEmployee zeroHours = new HourlyEmployee("Aina", 0, 15);
        System.out.println("Name: " + zeroHours.getName());
        System.out.println("Pay: RM" + zeroHours.pay());
    }
}
