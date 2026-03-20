/**
 * @author Grayson Abel
 */
public class Manager extends Employee {
    private int teamSize;
    private double bonus;

    public Manager(String name, int id, String email, double baseSalary,
                   int teamSize, double bonus) {
        super(name, id, email, baseSalary);
        this.teamSize = teamSize;
        this.bonus = bonus;
    }

    // Getters & Setters
    public int getTeamSize() { return teamSize; }
    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double calculateSalary() {
        // base + fixed bonus + (teamSize × 200)
        return getBaseSalary() + bonus + (teamSize * 200.0);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role       : Manager");
        System.out.println("Team Size  : " + teamSize);
        System.out.printf ("Bonus      : $%.2f%n", bonus);
        System.out.printf ("Total Pay  : $%.2f%n", calculateSalary());
        System.out.println();
    }
}