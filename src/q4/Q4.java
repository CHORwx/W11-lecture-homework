package q4;

public class Q4 {
    public static void main(String[] args) {
        Pass regular = new Pass();
        StudentPass student = new StudentPass();
        System.out.println("Regular trip: RM" + regular.fare());
        System.out.println("Student trip: RM" + student.fare());
        System.out.println("Student 0 trips: RM" + student.fare(0));
        System.out.println("Student 3 trips: RM" + student.fare(3));
    }
}

// fare() with no arguments, because it replaces the inherited Pass.fare(). fare(int trips) does not get @Override — it's an overload (a new method with a different parameter list), not an override, so Pass has nothing for it to replace. The annotation would actually be a compile error there.