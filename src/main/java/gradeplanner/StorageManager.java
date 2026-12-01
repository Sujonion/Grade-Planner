package gradeplanner;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StorageManager {
    private static final Path SAVE_FILE = Path.of("courses.json");
    // pretty printing is to make the gson easy to read and debug
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // a missing/unreadable file makes the program use an empty list instead of crashing
    public List<Course> load() {
        if (!Files.exists(SAVE_FILE)) {
            return new ArrayList<>();
        }
        try (Reader reader = Files.newBufferedReader(SAVE_FILE)) {
            Type listType = new TypeToken<List<Course>>() {}.getType();
            List<Course> loaded = gson.fromJson(reader, listType);
            // empty files return null instead of an empty list
            if (loaded == null) {
                return new ArrayList<>();
            }
            return loaded;
        } catch (IOException | JsonParseException e) {
            System.out.println("Could not read " + SAVE_FILE + ", starting with no courses.");
            return new ArrayList<>();
        }
    }

    public void save(List<Course> courses) {
        try {
            Files.writeString(SAVE_FILE, gson.toJson(courses));
        } catch (IOException e) {
            System.out.println("Could not save your courses. " + e.getMessage());
        }
    }
}