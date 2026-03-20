/**
 * @author Grayson Abel
 */

import java.util.ArrayList;

public class Department {
    private String departmentName;
    private final ArrayList<Employee> employees;

    public Department(String departmentName) {
        this.departmentName = departmentName;
        this.employees = new ArrayList<>();
    }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void addEmployee(Employee e) {
        if (e != null) {
            employees.add(e);
        }
    }

    public void displayAllEmployees() {
        System.out.println("=== Department: " + departmentName + " ===");
        for (Employee e : employees) {
            e.displayDetails();
        }
    }

    public double getTotalDepartmentSalary() {
        double sum = 0.0;
        for (Employee e : employees) {
            sum += e.calculateSalary();
        }
        return sum;
    }
}