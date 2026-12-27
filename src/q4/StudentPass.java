package q4;

public class StudentPass extends Pass {
    @Override
    public double fare() {
        return super.fare() / 2;
    }

    public double fare(int trips) {
        return fare() * trips;
    }
}
