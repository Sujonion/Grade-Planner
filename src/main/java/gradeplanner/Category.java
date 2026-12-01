package gradeplanner;

import java.util.ArrayList;
import java.util.List;

public class Category {

    // not final because gson needs to load the courses
    private String name;
    private double weight;
    private List<Assignment> assignments = new ArrayList<>();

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

    // counting and summing methods are here so GradeCalculator can be purely grade calculations
    public int gradedCount() {
        int count = 0;
        for (Assignment assignment : assignments) {
            if (assignment.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int upcomingCount() {
        return assignments.size() - gradedCount();
    }

    // only graded assignments are added
    public double sumOfScores() {
        double total = 0;
        for (Assignment assignment : assignments) {
            if (assignment.isCompleted()) {
                total += assignment.getScore();
            }
        }
        return total;
    }
}