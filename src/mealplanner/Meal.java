package mealplanner;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Meal - ABSTRACT base class. Breakfast, Lunch and Dinner extend it
 * and each give their own meal type and tip (inheritance + polymorphism).
 * Author: Emmanuel
 */
public abstract class Meal {

    protected String name;
    protected ArrayList<String> ingredients;

    public Meal(String name, ArrayList<String> ingredients) {
        this.name = name;
        this.ingredients = ingredients;
    }

    public String getName() { return name; }
    public ArrayList<String> getIngredients() { return ingredients; }

    public abstract String getMealType();
    public abstract String getTip();

    public String toFileString() {
        return getMealType() + ";" + name + ";" + String.join(",", ingredients);
    }

    // Rebuilds a meal from one line of meals.txt (returns null if the line is bad)
    public static Meal fromFileString(String line) {
        try {
            String[] p = line.split(";");
            ArrayList<String> ing = new ArrayList<String>(Arrays.asList(p[2].split(",")));
            if (p[0].equals("Breakfast")) {
                return new Breakfast(p[1], ing);
            } else if (p[0].equals("Lunch")) {
                return new Lunch(p[1], ing);
            }
            return new Dinner(p[1], ing);
        } catch (Exception e) {
            return null;
        }
    }
}
