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
}
