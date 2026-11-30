package gradeplanner;

public class Assignment {

    private final String name;
    private final Double score;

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