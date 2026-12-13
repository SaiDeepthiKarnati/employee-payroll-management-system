package Employee;

public class Employee {

    private int id;
    private String name;
    private String department;
    private String designation;
    private double basicSalary;
    private double allowances;
    private double deductions;

    public Employee(int id, String name, String department,
            String designation, double basicSalary,
            double allowances, double deductions) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
        this.allowances = allowances;
        this.deductions = deductions;
    }

    public Employee(String name, String department,
            String designation, double basicSalary,
            double allowances, double deductions) {

        this(0, name, department, designation,
                basicSalary, allowances, deductions);
    }

    public double calculateNetSalary() {
        return basicSalary + allowances - deductions;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getAllowances() {
        return allowances;
    }

    public double getDeductions() {
        return deductions;
    }
}
