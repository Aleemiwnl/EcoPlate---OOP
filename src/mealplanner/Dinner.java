package mealplanner;

import java.util.ArrayList;

/** Dinner - a type of Meal. Author: Emmanuel */
public class Dinner extends Meal {

    public Dinner(String name, ArrayList<String> ingredients) {
        super(name, ingredients);
    }

    @Override
    public String getMealType() { return "Dinner"; }

    @Override
    public String getTip() { return "Cook in batches and freeze the extra."; }
}
