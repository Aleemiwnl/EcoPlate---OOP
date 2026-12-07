package inventory;

import java.io.*;
import java.util.ArrayList;

/**
 * InventoryManager - holds the ArrayList of FoodItems and does the
 * Add / Display / Search / Delete work plus file reading and writing.
 * It is a "singleton" so the Meal Planner can read the SAME list.
 * Author: Abdul
 */
public class InventoryManager {

    private static final String FILE_NAME = "inventory.txt";
    private static InventoryManager instance;
    private ArrayList<FoodItem> items = new ArrayList<FoodItem>();

    public static InventoryManager getInstance() {
        if (instance == null) {
            instance = new InventoryManager();
        }
        return instance;
    }

    private InventoryManager() {
        load();
    }

    public ArrayList<FoodItem> getAll() {
        return items;
    }

    public void add(FoodItem item) {
        items.add(item);
        save();
    }

    public void remove(FoodItem item) {
        items.remove(item);
        save();
    }

    // Finds items whose name contains the search text
    public ArrayList<FoodItem> search(String text) {
        ArrayList<FoodItem> found = new ArrayList<FoodItem>();
        for (FoodItem item : items) {
            if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                found.add(item);
            }
        }
        return found;
    }

    // Writes every item to the file
    public void save() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (FoodItem item : items) {
                out.println(item.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Could not save inventory: " + e.getMessage());
        }
    }

    // Reads every item from the file (if it exists)
    public void load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                FoodItem item = FoodItem.fromFileString(line);
                if (item != null) {
                    items.add(item);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load inventory: " + e.getMessage());
        }
    }
}
