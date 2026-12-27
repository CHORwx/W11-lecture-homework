package q5;

public class Q5 {
    public static void main(String[] args) {
        CabinParcel c1 = new CabinParcel("C1", 7.0);
        CabinParcel c2 = new CabinParcel("C2", 7.1);
        System.out.println(c1.getId() + " at " + c1.weightKg + " kg: " + c1.allowed());
        System.out.println(c2.getId() + " at " + c2.weightKg + " kg: " + c2.allowed());
    }
}

//Parcel declares weightKg as protected, and protected fields are directly accessible from subclasses (including from another package in the original layout, as long as the access is on an object of the subclass type — which this is). That's exactly what protected is for.