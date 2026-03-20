/**
 * @author Grayson Abel
 */
public class Intern extends Employee {
    private String university;
    private int internshipMonths;

    public Intern(String name, int id, String email, double baseSalary, String university, int internshipMonths) {
        super(name, id, email, baseSalary);
        this.university = university;
        this.internshipMonths = internshipMonths;
    }

    // Getters & Setters
    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public int getInternshipMonths() { return internshipMonths; }
    public void setInternshipMonths(int internshipMonths) {
        this.internshipMonths = internshipMonths;
    }

    @Override
    public double calculateSalary() {
        // Intern salary: base only
        return getBaseSalary();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role       : Intern");
        System.out.println("University : " + university);
        System.out.println("Months     : " + internshipMonths);
        System.out.printf ("Total Pay  : $%.2f%n", calculateSalary());
        System.out.println();
    }
}
