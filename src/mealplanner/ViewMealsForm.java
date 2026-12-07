package mealplanner;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import main_app.Theme;

/** ViewMealsForm - table of planned meals with search and delete. Author: Emmanuel */
public class ViewMealsForm extends JFrame {

    private MealManager manager = MealManager.getInstance();
    private DefaultTableModel model = Theme.readOnlyModel("Meal", "Type", "Ingredients", "Expiry Alert", "Tip");
    private JTable table = Theme.table(model);
    private JTextField searchField = new JTextField(14);
    private ArrayList<Meal> shown = new ArrayList<Meal>();

    public ViewMealsForm(JFrame parent) {
        Theme.setupFrame(this, "View Meals", parent, 800, 460);
        setLayout(new BorderLayout());
        add(Theme.header("Your Meals", "EcoPlate - Meal Planner"), BorderLayout.NORTH);

        JButton searchBtn = Theme.button("Search");
        JButton showAllBtn = Theme.button("Show All");
        JPanel center = new JPanel(new BorderLayout());
        center.add(Theme.searchBar("Meal name:", searchField, searchBtn, showAllBtn), BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        JButton deleteBtn = Theme.button("Delete Selected");
        JButton backBtn = Theme.button("Back");
        add(Theme.buttonRow(deleteBtn, backBtn), BorderLayout.SOUTH);

        searchBtn.addActionListener(e -> refresh(manager.search(searchField.getText().trim())));
        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            refresh(manager.getAll());
        });
        deleteBtn.addActionListener(e -> deleteSelected());
        backBtn.addActionListener(e -> dispose());

        refresh(manager.getAll());
    }

    private void refresh(ArrayList<Meal> list) {
        shown = new ArrayList<Meal>(list);
        model.setRowCount(0);
        for (Meal m : shown) {
            ArrayList<String> expiring = manager.getExpiringIngredients(m);
            String alert = expiring.isEmpty() ? "None" : "Uses expiring: " + String.join(", ", expiring);
            model.addRow(new Object[]{m.getName(), m.getMealType(), String.join(", ", m.getIngredients()),
                alert, m.getTip()});
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Click a meal in the table first.");
            return;
        }
        Meal meal = shown.get(row);
        int answer = JOptionPane.showConfirmDialog(this, "Delete " + meal.getName() + "?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            manager.remove(meal);
            refresh(manager.getAll());
        }
    }
}
