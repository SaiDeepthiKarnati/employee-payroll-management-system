package EmployeeDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DBConnection.DBConnection;
import Employee.Employee;

public class EmployeeDAO {

    // Add Employee
    public boolean addEmployee(Employee emp) throws SQLException {

        String sql = "INSERT INTO employees "
                + "(name, department, designation, basic_salary, "
                + "allowances, deductions) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getBasicSalary());
            ps.setDouble(5, emp.getAllowances());
            ps.setDouble(6, emp.getDeductions());

            return ps.executeUpdate() > 0;
        }
    }

    // View All Employees
    public List<Employee> getAllEmployees() throws SQLException {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getDouble("basic_salary"),
                        rs.getDouble("allowances"),
                        rs.getDouble("deductions")
                );

                employees.add(emp);
            }
        }

        return employees;
    }

    // Search Employee
    public Employee getEmployeeById(int id) throws SQLException {

        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Employee(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("department"),
                            rs.getString("designation"),
                            rs.getDouble("basic_salary"),
                            rs.getDouble("allowances"),
                            rs.getDouble("deductions")
                    );
                }
            }
        }

        return null;
    }

    // Update Employee
    public boolean updateEmployee(Employee emp) throws SQLException {

        String sql = "UPDATE employees SET name=?, department=?, "
                + "designation=?, basic_salary=?, allowances=?, "
                + "deductions=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getBasicSalary());
            ps.setDouble(5, emp.getAllowances());
            ps.setDouble(6, emp.getDeductions());
            ps.setInt(7, emp.getId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete Employee
    public boolean deleteEmployee(int id) throws SQLException {

        String sql = "DELETE FROM employees WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
