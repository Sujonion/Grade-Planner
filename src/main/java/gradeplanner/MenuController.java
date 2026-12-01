package gradeplanner;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class MenuController {

    private final List<Course> courses;
    private final StorageManager storage;
    private final Scanner scanner = new Scanner(System.in);

    // passing a list and the storage in the constructor makes the class more simple
    public MenuController(List<Course> courses, StorageManager storage) {
        this.courses = courses;
        this.storage = storage;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option", 1, 7);
            switch (choice) {
                case 1 -> addCourse();
                case 2 -> addAssignment();
                case 3 -> showCurrentGrades();
                case 4 -> showTargetGrade();
                case 5 -> showRanking();
                case 6 -> showWhatIf();
                case 7 -> running = false;
            }
        }
        System.out.println("Exited.");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Add a course");
        System.out.println("2. Add an assignment");
        System.out.println("3. View current grades");
        System.out.println("4. Target grade calculator");
        System.out.println("5. Rank upcoming assignments");
        System.out.println("6. What-if mode");
        System.out.println("7. Exit");
    }

    private void addCourse() {
        String name = readString("Course name");
        Course course = new Course(name);
        // weights are added until they use up exactly 100 percent so invalid courses can't be made
        double remaining = 100;
        while (remaining > 0.0001) {
            System.out.printf("Weight left to assign is %.2f percent\n", remaining);
            String categoryName = readString("Category name");
            // the small added amount is to stop floating point leftovers from blocking the last category
            double weight = readDouble("Weight in percent", 0.01, remaining + 0.0001);
            course.addCategory(new Category(categoryName, weight));
            remaining = remaining - weight;
        }
        courses.add(course);
        // saving right after every change keeps the program from losing work and data
        storage.save(courses);
        System.out.println("Added " + name + ".");
    }

    private void addAssignment() {
        Course course = pickCourse();
        if (course == null) {
            return;
        }
        Category category = pickCategory(course);
        String name = readString("Assignment name");

        // the null score marks the assignment as upcoming and not graded
        Double score = null;
        if (readYesNo("Has it been graded already")) {
            score = readDouble("Score as a percent from 0 to 100", 0, 100);
        }
        category.addAssignment(new Assignment(name, score));
        storage.save(courses);
        System.out.println("Added " + name + ".");
    }

    private void showCurrentGrades() {
        if (courses.isEmpty()) {
            System.out.println("No courses yet.");
            return;
        }
        for (Course course : courses) {
            Double grade = GradeCalculator.currentGrade(course);
            if (grade == null) {
                System.out.println(course.getName() + " - no graded work yet");
            } else {
                System.out.printf("%s - %.2f%%\n", course.getName(), grade);
            }
        }
    }

    private void showTargetGrade() {
        Course course = pickCourse();
        if (course == null) {
            return;
        }
        double target = readDouble("Target grade as a percent", 0, 100);
        Double needed = GradeCalculator.neededAverage(course, target);

        // exits it early so nothing is printed when there is nothing to print
        if (needed == null) {
            System.out.println("There is no upcoming work in this course, so nothing left can change your grade.");
            return;
        }
        // these messages cover what the student wants to know
        // whether the target is safe, impossible, or reachable
        if (needed <= 0) {
            System.out.println("You have already locked in this target, even with zeros on all remaining work.");
        } else if (needed > 100) {
            System.out.printf("Out of reach. You would need %.2f%% on average, which is above 100.\n", needed);
        } else {
            System.out.printf("You need an average of %.2f%% on the remaining work.\n", needed);
        }
        System.out.println("Most important upcoming work");
        printRanking(course, 3);
    }

    private void showRanking() {
        Course course = pickCourse();
        if (course == null) {
            return;
        }
        printRanking(course, Integer.MAX_VALUE);
    }

    // the limit lets the target calculator show only the top few while the ranking menu shows all of them
    private void printRanking(Course course, int limit) {
        List<GradeCalculator.RankedAssignment> ranked = GradeCalculator.rankUpcoming(course);
        if (ranked.isEmpty()) {
            System.out.println("No upcoming assignments.");
            return;
        }
        int shown = Math.min(limit, ranked.size());
        for (int i = 0; i < shown; i++) {
            GradeCalculator.RankedAssignment item = ranked.get(i);
            System.out.printf("%d. %s (%s) can move your final grade by up to %.2f points\n",
                    i + 1, item.assignmentName(), item.categoryName(), item.impact());
        }
    }

    private void showWhatIf() {
        Course course = pickCourse();
        if (course == null) {
            return;
        }

        // add all the ungraded assignments into a list
        List<Assignment> upcoming = new ArrayList<>();
        for (Category category : course.getCategories()) {
            for (Assignment assignment : category.getAssignments()) {
                if (!assignment.isCompleted()) {
                    upcoming.add(assignment);
                }
            }
        }
        if (upcoming.isEmpty()) {
            System.out.println("No upcoming assignments to test.");
            return;
        }
        for (int i = 0; i < upcoming.size(); i++) {
            System.out.println((i + 1) + ". " + upcoming.get(i).getName());
        }
        Assignment chosen = upcoming.get(readInt("Pick an assignment", 1, upcoming.size()) - 1);
        double score = readDouble("Hypothetical score as a percent from 0 to 100", 0, 100);

        // no save call to keep the what-if from changing real data
        Double before = GradeCalculator.currentGrade(course);
        Double after = GradeCalculator.whatIfGrade(course, chosen, score);
        if (before == null) {
            System.out.printf("With that score your grade would be %.2f%%\n", after);
        } else {
            System.out.printf("Your grade would go from %.2f%% to %.2f%%\n", before, after);
        }
    }

    private Course pickCourse() {
        if (courses.isEmpty()) {
            System.out.println("No courses yet.");
            return null;
        }
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i).getName());
        }
        int choice = readInt("Pick a course", 1, courses.size());
        return courses.get(choice - 1);
    }

    private Category pickCategory(Course course) {
        for (int i = 0; i < course.getCategories().size(); i++) {
            Category category = course.getCategories().get(i);
            System.out.println((i + 1) + ". " + category.getName());
        }
        int choice = readInt("Pick a category", 1, course.getCategories().size());
        return course.getCategories().get(choice - 1);
    }

    // read helpers
    // they loop until it gets a valid input so the rest of the program only has to deal with valid values
    private String readString(String prompt) {
        while (true) {
            System.out.print(prompt + " > ");
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Please enter something.");
        }
    }

    private double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt + " > ");
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("Enter a number between %.2f and %.2f.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("That is not a number.");
            }
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + " > ");
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Enter a whole number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number.");
            }
        }
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n) > ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("y")) {
                return true;
            }
            if (answer.equals("n")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}
