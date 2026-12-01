package gradeplanner;

public class Assignment {

    // not final because gson needs to load the courses
    private String name;
    // a null score means the assignment hasn't been graded yet
    private Double score;

    public Assignment(String name, Double score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }
    public Double getScore() {
        return score;
    }
    public boolean isCompleted() {
        return score != null;
    }
}