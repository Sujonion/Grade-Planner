package gradeplanner;

import java.util.ArrayList;
import java.util.List;

public class Category {

    private final String name;
    private final double weight;
    private final List<Assignment> assignments = new ArrayList<>();

    public Category(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }

    public int gradedCount() {
        int count = 0;
        for (Assignment ass : assignments) {
            if (ass.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int upcomingCount() {
        return assignments.size() - gradedCount();
    }

    public double sumOfScores() {
        double total = 0;
        for (Assignment ass : assignments) {
            if (ass.isCompleted()) {
                total += ass.getScore();
            }
        }
        return total;
    }
}