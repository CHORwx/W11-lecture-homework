package q1;

public class HourlyEmployee extends Employee {
    private int hoursWorked;
    private int hourlyRate;

    public HourlyEmployee(String name, int hoursWorked, int hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public int pay() {
        return hoursWorked * hourlyRate;
    }
}
