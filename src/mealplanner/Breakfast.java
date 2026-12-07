package mealplanner;

import java.util.ArrayList;

/** Breakfast - a type of Meal. Author: Emmanuel */
public class Breakfast extends Meal {

    public Breakfast(String name, ArrayList<String> ingredients) {
        super(name, ingredients);
    }

    @Override
    public String getMealType() { return "Breakfast"; }

    @Override
    public String getTip() { return "Quick to make - great for busy mornings."; }
}
