package gradeplanner;

public class Main {
    public static void main(String[] args) {
        Course course = new Course("CS 180");
        Category exams = new Category("Exams", 60);
        exams.addAssignment(new Assignment("Exam 1", 88.0));
        course.addCategory(exams);
        System.out.println(course.getName() + " has " + course.getCategories().size() + " category");
    }
}