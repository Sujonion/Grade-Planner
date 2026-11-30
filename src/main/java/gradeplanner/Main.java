package gradeplanner;

public class Main {
    public static void main(String[] args) {
        StorageManager storage = new StorageManager();
        MenuController menu = new MenuController(storage.load(), storage);
        menu.run();
    }
}