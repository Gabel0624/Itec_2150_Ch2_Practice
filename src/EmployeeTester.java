/**
 * Grayson Abel
 */
public class EmployeeTester {
    static void main(String[] args) {
        // 1) Declare a Manager, two Developers, and one Intern
        Manager m1 = new Manager(
                "Ava Brown", 1001, "ava.brown@company.com", 8000.0,
                6, 2500.0
        );

        Developer d1 = new Developer(
                "Liam Chen", 1002, "liam.chen@company.com", 6500.0,
                "Java", true
        );

        Developer d2 = new Developer(
                "Noah Patel", 1003, "noah.patel@company.com", 6200.0,
                "Python", false
        );

        Intern i1 = new Intern(
                "Mia Rivera", 1004, "mia.rivera@company.com", 2500.0,
                "Georgia Tech", 6
        );

        // 2) Add all employees to a Department
        Department eng = new Department("Engineering");
        eng.addEmployee(m1);
        eng.addEmployee(d1);
        eng.addEmployee(d2);
        eng.addEmployee(i1);

        // 3) Modify at least one field using a setter (e.g., change the programming language)
        d2.setProgrammingLanguage("C#");
        d2.setHasCertification(true); // also flip certification to show effect

        // 4) Display each employee’s details and salary
        eng.displayAllEmployees();

        // 5) Print the total salary of the department
        System.out.printf("TOTAL Department Salary: $%.2f%n", eng.getTotalDepartmentSalary());
    }
}