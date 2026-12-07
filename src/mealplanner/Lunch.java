package mealplanner;

import java.util.ArrayList;

/** Lunch - a type of Meal. Author: Emmanuel */
public class Lunch extends Meal {

    public Lunch(String name, ArrayList<String> ingredients) {
        super(name, ingredients);
    }

    @Override
    public String getMealType() { return "Lunch"; }

    @Override
    public String getTip() { return "Make extra and use leftovers tomorrow."; }
}
