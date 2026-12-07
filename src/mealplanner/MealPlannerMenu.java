package mealplanner;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import main_app.Theme;

/** MealPlannerMenu - landing screen for the Meal Planner section. Author: Emmanuel */
public class MealPlannerMenu extends JFrame {

    public MealPlannerMenu(JFrame parent) {
        Theme.setupFrame(this, "Meal Planner", parent, 460, 380);
        setLayout(new BorderLayout());

        JButton createBtn = Theme.button("Create Meal");
        JButton viewBtn = Theme.button("View Meals");
        JButton backBtn = Theme.button("Back to Main Menu");

        add(Theme.menuPanel("Meal Planner", "EcoPlate - Section 2", createBtn, viewBtn, backBtn),
                BorderLayout.CENTER);

        createBtn.addActionListener(e -> Theme.open(this, new CreateMealForm(this)));
        viewBtn.addActionListener(e -> Theme.open(this, new ViewMealsForm(this)));
        backBtn.addActionListener(e -> dispose());
    }
}
