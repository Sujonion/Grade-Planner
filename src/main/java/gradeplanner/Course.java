package gradeplanner;

import java.util.ArrayList;
import java.util.List;

public class Course {

    private final String name;
    private final List<Category> categories = new ArrayList<>();

    public Course(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void addCategory(Category category) {
        categories.add(category);
    }
}
