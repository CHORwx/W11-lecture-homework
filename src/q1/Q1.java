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

// HourlyEmployee can display the name without declaring its own name field because of inheritance. The name field lives in Employee, and HourlyEmployee inherits the public getName() method from its parent. Since name itself is private, the subclass can't touch the field directly — but it doesn't need to, because super(name) stores it in the parent and getName() retrieves it on the subclass's behalf. That's exactly why the private field plus public getter design works well here.
