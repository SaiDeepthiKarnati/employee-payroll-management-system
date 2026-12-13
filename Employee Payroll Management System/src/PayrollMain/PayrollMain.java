package PayrollMain;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import Employee.Employee;
import EmployeeDAO.EmployeeDAO;

public class PayrollMain {

    static Scanner sc = new Scanner(System.in);
    static EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE PAYROLL MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Payslip");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt();

            try {
                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        viewEmployees();
                        break;

                    case 3:
                        searchEmployee();
                        break;

                    case 4:
                        updateEmployee();
                        break;

                    case 5:
                        deleteEmployee();
                        break;

                    case 6:
                        generatePayslip();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }

        } while (choice != 7);

        sc.close();
    }

    // Add Employee
    public static void addEmployee() throws SQLException {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = readDouble();

        System.out.print("Enter Allowances: ");
        double allowances = readDouble();

        System.out.print("Enter Deductions: ");
        double deductions = readDouble();

        if (basic < 0 || allowances < 0 || deductions < 0
                || deductions > basic + allowances) {
            System.out.println("Invalid salary details!");
            return;
        }

        Employee emp = new Employee(name, department,
                designation, basic, allowances, deductions);

        if (dao.addEmployee(emp)) {
            System.out.println("Employee added successfully!");
        }
    }

    // View Employees
    public static void viewEmployees() throws SQLException {

        List<Employee> employees = dao.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        System.out.println("\nID | Name | Department | Designation | Net Salary");

        for (Employee emp : employees) {

            System.out.println(
                    emp.getId() + " | "
                    + emp.getName() + " | "
                    + emp.getDepartment() + " | "
                    + emp.getDesignation() + " | "
                    + emp.calculateNetSalary()
            );
        }
    }

    // Search Employee
    public static void searchEmployee() throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = readInt();

        Employee emp = dao.getEmployeeById(id);

        if (emp != null) {
            displayEmployee(emp);
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Update Employee
    public static void updateEmployee() throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = readInt();

        Employee old = dao.getEmployeeById(id);

        if (old == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Department: ");
        String department = sc.nextLine();

        System.out.print("Enter New Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter New Basic Salary: ");
        double basic = readDouble();

        System.out.print("Enter New Allowances: ");
        double allowances = readDouble();

        System.out.print("Enter New Deductions: ");
        double deductions = readDouble();

        if (basic < 0 || allowances < 0 || deductions < 0
                || deductions > basic + allowances) {
            System.out.println("Invalid salary details!");
            return;
        }

        Employee emp = new Employee(id, name, department,
                designation, basic, allowances, deductions);

        if (dao.updateEmployee(emp)) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Update failed!");
        }
    }

    // Delete Employee
    public static void deleteEmployee() throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = readInt();

        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Generate Payslip
    public static void generatePayslip() throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = readInt();

        Employee emp = dao.getEmployeeById(id);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.println("\n========== MONTHLY PAYSLIP ==========");
        System.out.println("Employee ID : " + emp.getId());
        System.out.println("Name        : " + emp.getName());
        System.out.println("Department  : " + emp.getDepartment());
        System.out.println("Designation : " + emp.getDesignation());
        System.out.println("-------------------------------------");
        System.out.println("Basic Salary: " + emp.getBasicSalary());
        System.out.println("Allowances  : " + emp.getAllowances());
        System.out.println("Deductions  : " + emp.getDeductions());
        System.out.println("-------------------------------------");
        System.out.println("Net Salary  : " + emp.calculateNetSalary());
        System.out.println("=====================================");
    }

    // Display Employee Details
    public static void displayEmployee(Employee emp) {

        System.out.println("\nEmployee Details");
        System.out.println("ID          : " + emp.getId());
        System.out.println("Name        : " + emp.getName());
        System.out.println("Department  : " + emp.getDepartment());
        System.out.println("Designation : " + emp.getDesignation());
        System.out.println("Basic Salary: " + emp.getBasicSalary());
        System.out.println("Allowances  : " + emp.getAllowances());
        System.out.println("Deductions  : " + emp.getDeductions());
        System.out.println("Net Salary  : " + emp.calculateNetSalary());
    }

    // Safe Integer Input
    public static int readInt() {

        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine());

                if (value < 0) {
                    System.out.print("Enter a valid positive number: ");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // Safe Double Input
    public static double readDouble() {

        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine());

                if (!Double.isFinite(value)) {
                    System.out.print("Enter a valid amount: ");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }
}
