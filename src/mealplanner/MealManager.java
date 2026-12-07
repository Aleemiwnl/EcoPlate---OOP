package mealplanner;

import inventory.FoodItem;
import inventory.InventoryManager;
import java.io.*;
import java.util.ArrayList;

/**
 * MealManager - holds the ArrayList of Meals, does Add / Search / Delete,
 * saves to meals.txt, and checks meals against the Inventory for expiring food.
 * Author: Emmanuel
 */
public class MealManager {

    private static final String FILE_NAME = "meals.txt";
    private static MealManager instance;
    private ArrayList<Meal> meals = new ArrayList<Meal>();

    public static MealManager getInstance() {
        if (instance == null) {
            instance = new MealManager();
        }
        return instance;
    }

    private MealManager() {
        load();
    }

    public ArrayList<Meal> getAll() {
        return meals;
    }

    public void add(Meal meal) {
        meals.add(meal);
        save();
    }

    public void remove(Meal meal) {
        meals.remove(meal);
        save();
    }

    public ArrayList<Meal> search(String text) {
        ArrayList<Meal> found = new ArrayList<Meal>();
        for (Meal m : meals) {
            if (m.getName().toLowerCase().contains(text.toLowerCase())) {
                found.add(m);
            }
        }
        return found;
    }

    // Returns the ingredients of this meal that are about to expire in the inventory
    public ArrayList<String> getExpiringIngredients(Meal meal) {
        ArrayList<String> expiring = new ArrayList<String>();
        for (String ingredient : meal.getIngredients()) {
            for (FoodItem item : InventoryManager.getInstance().getAll()) {
                if (item.getName().equalsIgnoreCase(ingredient) && item.isExpiringSoon()
                        && !expiring.contains(ingredient)) {
                    expiring.add(ingredient);
                }
            }
        }
        return expiring;
    }

    public void save() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Meal m : meals) {
                out.println(m.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Could not save meals: " + e.getMessage());
        }
    }

    public void load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                Meal m = Meal.fromFileString(line);
                if (m != null) {
                    meals.add(m);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load meals: " + e.getMessage());
        }
    }
}
