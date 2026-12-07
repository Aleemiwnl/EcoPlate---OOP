package mealplanner;

import inventory.FoodItem;
import inventory.InventoryManager;
import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.*;
import main_app.Theme;

/**
 * CreateMealForm - name a meal, pick its type and choose ingredients
 * from the inventory. Warns if any ingredient is about to expire.
 * Author: Emmanuel
 */
public class CreateMealForm extends JFrame {

    private JTextField nameField = new JTextField(15);
    private JComboBox<String> typeBox = new JComboBox<String>(new String[]{"Breakfast", "Lunch", "Dinner"});
    private DefaultListModel<String> listModel = new DefaultListModel<String>();
    private JList<String> ingredientList = new JList<String>(listModel);

    public CreateMealForm(JFrame parent) {
        Theme.setupFrame(this, "Create Meal", parent, 460, 500);
        setLayout(new BorderLayout());
        add(Theme.header("Create a Meal", "EcoPlate - Meal Planner"), BorderLayout.NORTH);

        // Fill the list with the names of everything in the inventory
        for (FoodItem item : InventoryManager.getInstance().getAll()) {
            listModel.addElement(item.getName());
        }
        JScrollPane scroll = new JScrollPane(ingredientList);
        scroll.setPreferredSize(new java.awt.Dimension(200, 150));

        JPanel form = Theme.formPanel();
        Theme.addRow(form, 0, "Meal name:", nameField);
        Theme.addRow(form, 1, "Meal type:", typeBox);
        Theme.addRow(form, 2, "Ingredients (Ctrl+click for many):", scroll);
        add(form, BorderLayout.CENTER);

        JButton saveBtn = Theme.button("Save Meal");
        JButton backBtn = Theme.button("Back");
        add(Theme.buttonRow(saveBtn, backBtn), BorderLayout.SOUTH);

        saveBtn.addActionListener(e -> saveMeal());
        backBtn.addActionListener(e -> dispose());
    }

    private void saveMeal() {
        String name = nameField.getText().trim().replace(";", " ");
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a meal name.");
            return;
        }
        ArrayList<String> ingredients = new ArrayList<String>(ingredientList.getSelectedValuesList());
        if (ingredients.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pick at least one ingredient.\n"
                    + "(Add groceries in the Inventory Tracker first.)");
            return;
        }

        Meal meal;
        String type = (String) typeBox.getSelectedItem();
        if (type.equals("Breakfast")) {
            meal = new Breakfast(name, ingredients);
        } else if (type.equals("Lunch")) {
            meal = new Lunch(name, ingredients);
        } else {
            meal = new Dinner(name, ingredients);
        }
        MealManager manager = MealManager.getInstance();
        manager.add(meal);

        // The alert from the user story
        ArrayList<String> expiring = manager.getExpiringIngredients(meal);
        if (expiring.isEmpty()) {
            JOptionPane.showMessageDialog(this, name + " saved!");
        } else {
            JOptionPane.showMessageDialog(this, name + " saved!\nGreat choice - it uses food that is about to expire:\n"
                    + String.join(", ", expiring), "Expiry Alert", JOptionPane.WARNING_MESSAGE);
        }
        nameField.setText("");
        ingredientList.clearSelection();
    }
}
