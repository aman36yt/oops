package ProjectRoot.university.staff;

public class Professor implements StaffDetails {
    private final String name;
    private final String department;
    private final double basicPay;
    private final double allowance;

    public Professor(String name, String department, double basicPay, double allowance) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Professor name cannot be null or empty.");
        }
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Invalid department.");
        }
        if (basicPay < 0 || allowance < 0) {
            throw new IllegalArgumentException("Salary components cannot be negative.");
        }

        this.name = name.trim();
        this.department = department.trim();
        this.basicPay = basicPay;
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return basicPay + allowance;
    }

    @Override
    public void display() {
        System.out.println("Professor Details");
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.printf("Salary: %.2f%n", calculateSalary());
    }
}