package gradeplanner;

import java.util.ArrayList;
import java.util.List;

public class GradeCalculator {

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

    public record RankedAssignment(String assignmentName, String categoryName, double impact) {}

    public static List<RankedAssignment> rankUpcoming(Course course) {
        double totalWeight = 0;
        for (int i = 0; i < course.getCategories().size(); i++) {
            Category category = course.getCategories().get(i);
            if (!category.getAssignments().isEmpty()) {
                totalWeight += category.getWeight();
            }
        }

        List<RankedAssignment> ranked = new ArrayList<>();
        for (int i = 0; i < course.getCategories().size(); i++) {
            Category category = course.getCategories().get(i);
            int size = category.getAssignments().size();
            for (int j = 0; j < size; j++) {
                Assignment assignment = category.getAssignments().get(j);
                if (!assignment.isCompleted()) {
                    double impact = category.getWeight() / size / totalWeight * 100;
                    ranked.add(new RankedAssignment(assignment.getName(), category.getName(), impact));
                }
            }
        }
        ranked.sort((a, b) -> Double.compare(b.impact(), a.impact()));
        return ranked;
    }

    public static Double whatIfGrade(Course course, Assignment target, double hypotheticalScore) {
        Course copy = new Course(course.getName());
        for (int i = 0; i < course.getCategories().size(); i++) {
            Category original = course.getCategories().get(i);
            Category replica = new Category(original.getName(), original.getWeight());
            for (int j = 0; j < original.getAssignments().size(); j++) {
                Assignment assignment = original.getAssignments().get(j);
                if (assignment == target) {
                    replica.addAssignment(new Assignment(assignment.getName(), hypotheticalScore));
                } else {
                    replica.addAssignment(assignment);
                }
            }
            copy.addCategory(replica);
        }
        return currentGrade(copy);
    }
}
