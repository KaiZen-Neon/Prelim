abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String id, String name, double fixedPay) {
        super(id, name);
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String id, String name, double hours, double rate) {
        super(id, name);
        this.hoursWorked = hours;
        this.hourlyRate = rate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}

public class EmployeePayCalculator {
    public static void main(String[] args) {
        Employee[] employees = {
            new SalariedEmployee("E101", "Ana", 15000),
            new HourlyEmployee("E102", "Ben", 20, 200)
        };

        for (Employee e : employees) {
            System.out.printf("%s | %s | PHP %,.2f%n",
                    e.getEmployeeId(), e.getName(), e.calculatePay());
        }
    }
}
