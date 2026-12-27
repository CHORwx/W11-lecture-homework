public class q1 {
    public static void main(String[] args) {
        HourlyEmployee aina1 = new HourlyEmployee("Aina", 12, 15);
        System.out.println("Name: " + aina1.getName() + ", Pay: RM" + aina1.pay());

        HourlyEmployee aina2 = new HourlyEmployee("Aina", 0, 15);
        System.out.println("Name: " + aina2.getName() + ", Pay: RM" + aina2.pay());
    }
}

class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class HourlyEmployee extends Employee {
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
