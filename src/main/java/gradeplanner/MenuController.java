package gradeplanner;

import java.util.List;
import java.util.Scanner;

public class MenuController {

    private final List<Course> courses;
    private final Scanner scanner = new Scanner(System.in);

    public MenuController(List<Course> courses) {
        this.courses = courses;
    }

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add a course\n2. Exit");
            int choice = readInt("Choose an option", 1, 2);
            switch (choice) {
                case 1 -> addCourse();
                case 2 -> running = false;
            }
        }
        System.out.println("Goodbye.");
    }

    private void addCourse() {
        String name = readString("Course name");
        Course course = new Course(name);
        double remaining = 100;
        while (remaining > 0.0001) {
            System.out.printf("Weight left to assign is %.2f percent\n", remaining);
            String categoryName = readString("Category name");
            double weight = readDouble("Weight in percent", 0.01, remaining + 0.0001);
            course.addCategory(new Category(categoryName, weight));
            remaining = remaining - weight;
        }
        courses.add(course);
        System.out.println("Added " + name + ".");
    }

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
                System.out.printf("Enter a number between %.2f and %.2f.%n", min, max);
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
