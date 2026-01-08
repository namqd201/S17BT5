public class Project {
    private int id;
    private String name;
    private double budget;

    public Project() {}

    public Project(String name, double budget) {
        this.name = name;
        this.budget = budget;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Budget: " + budget;
    }
}