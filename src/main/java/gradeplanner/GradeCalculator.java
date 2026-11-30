package gradeplanner;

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
}
