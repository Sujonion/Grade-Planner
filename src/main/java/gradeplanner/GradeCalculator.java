package gradeplanner;

import java.util.ArrayList;
import java.util.List;

public class GradeCalculator {

    // uses only graded work to calculate the grade
    // skips empty categories and empty courses
    public static Double currentGrade(Course course) {
        double weightedSum = 0;
        double weightUsed = 0;
        for (Category category : course.getCategories()) {
            if (category.gradedCount() > 0) {
                double average = category.sumOfScores() / category.gradedCount();
                weightedSum += category.getWeight() * average;
                weightUsed += category.getWeight();
            }
        }
        if (weightUsed == 0) {
            return null;
        }
        return weightedSum / weightUsed;
    }

    // final grade = (knownPart + X * upcomingPart) / totalWeight
    // solves for X which is the average needed
    // returns null when there's no more ungraded assignments
    // empty categories are skipped
    public static Double neededAverage(Course course, double target) {
        double totalWeight = 0;
        double knownPart = 0;
        double upcomingPart = 0;
        for (Category category : course.getCategories()) {
            int size = category.getAssignments().size();
            if (size > 0) {
                totalWeight += category.getWeight();
                knownPart += category.getWeight() * category.sumOfScores() / size;
                upcomingPart += category.getWeight() * category.upcomingCount() / size;
            }
        }
        if (upcomingPart == 0) {
            return null;
        }
        return (target * totalWeight - knownPart) / upcomingPart;
    }

    // holds one row of the ranking so the menu can print it without knowing how impact is computed
    public record RankedAssignment(String assignmentName, String categoryName, double impact) {}

    // impact is how many points of the final grade change between scoring 0 and 100 on an assignment
    // assignments get equal shares of a category's weight
    // empty categories are excluded from the total to match neededAverage
    public static List<RankedAssignment> rankUpcoming(Course course) {
        double totalWeight = 0;
        for (Category category : course.getCategories()) {
            if (!category.getAssignments().isEmpty()) {
                totalWeight += category.getWeight();
            }
        }

        List<RankedAssignment> ranked = new ArrayList<>();
        for (Category category : course.getCategories()) {
            int size = category.getAssignments().size();
            for (Assignment assignment : category.getAssignments()) {
                if (!assignment.isCompleted()) {
                    double impact = category.getWeight() / size / totalWeight * 100;
                    ranked.add(new RankedAssignment(assignment.getName(), category.getName(), impact));
                }
            }
        }
        // sorts by higher impact first
        ranked.sort((a, b) -> Double.compare(b.impact(), a.impact()));
        return ranked;
    }

    // works on a copy so hypothetical scores can't change/save the real course
    // the target is matched by identity because assignments may share names
    public static Double whatIfGrade(Course course, Assignment target, double hypotheticalScore) {
        Course copy = new Course(course.getName());
        for (Category original : course.getCategories()) {
            Category replica = new Category(original.getName(), original.getWeight());
            for (Assignment assignment : original.getAssignments()) {
                if (assignment == target) {
                    replica.addAssignment(new Assignment(assignment.getName(), hypotheticalScore));
                } else {
                    // other assignments are reused
                    replica.addAssignment(assignment);
                }
            }
            copy.addCategory(replica);
        }
        return currentGrade(copy);
    }
}
