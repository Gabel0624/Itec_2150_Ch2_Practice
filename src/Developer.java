/**
 * @author Grayson Abel
 */
public class Developer extends Employee {
    private String programmingLanguage;
    private boolean hasCertification;

    // Flat certification bonus (adjust as needed)
    private static final double CERTIFICATION_BONUS = 1500.0;

    public Developer(String name, int id, String email, double baseSalary, String programmingLanguage, boolean hasCertification) {
        super(name, id, email, baseSalary);
        this.programmingLanguage = programmingLanguage;
        this.hasCertification = hasCertification;
    }

    // Getters & Setters
    public String getProgrammingLanguage() { return programmingLanguage; }
    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    public boolean isHasCertification() { return hasCertification; }
    public void setHasCertification(boolean hasCertification) {
        this.hasCertification = hasCertification;
    }

    @Override
    public double calculateSalary() {
        // If certified, add a bonus; otherwise just base
        return getBaseSalary() + (hasCertification ? CERTIFICATION_BONUS : 0.0);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role       : Developer");
        System.out.println("Language   : " + programmingLanguage);
        System.out.println("Certified  : " + (hasCertification ? "Yes" : "No"));
        System.out.printf ("Total Pay  : $%.2f%n", calculateSalary());
        System.out.println();
    }
}