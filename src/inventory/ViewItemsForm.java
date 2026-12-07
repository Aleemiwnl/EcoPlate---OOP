package inventory;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import main_app.Theme;

/**
 * ViewItemsForm - shows all items in a table. Search by name, delete selected.
 * Author: Abdul
 */
public class ViewItemsForm extends JFrame {

    private InventoryManager manager = InventoryManager.getInstance();
    private DefaultTableModel model = Theme.readOnlyModel("Name", "Qty", "Type", "Expiry Date", "Days Left", "Status");
    private JTable table = Theme.table(model);
    private JTextField searchField = new JTextField(14);
    private ArrayList<FoodItem> shown = new ArrayList<FoodItem>(); // items currently in the table

    public ViewItemsForm(JFrame parent) {
        Theme.setupFrame(this, "View Items", parent, 720, 460);
        setLayout(new BorderLayout());
        add(Theme.header("Your Groceries", "EcoPlate - Inventory Tracker"), BorderLayout.NORTH);

        JButton searchBtn = Theme.button("Search");
        JButton showAllBtn = Theme.button("Show All");
        JPanel center = new JPanel(new BorderLayout());
        center.add(Theme.searchBar("Item name:", searchField, searchBtn, showAllBtn), BorderLayout.NORTH);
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

    // Fill the table with the given list
    private void refresh(ArrayList<FoodItem> list) {
        shown = new ArrayList<FoodItem>(list);
        model.setRowCount(0);
        for (FoodItem item : shown) {
            model.addRow(new Object[]{item.getName(), item.getQuantity(), item.getCategory(),
                item.getExpiryDate(), item.daysLeft(), item.getStatus()});
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Click an item in the table first.");
            return;
        }
        FoodItem item = shown.get(row);
        int answer = JOptionPane.showConfirmDialog(this, "Delete " + item.getName() + "?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            manager.remove(item);
            refresh(manager.getAll());
        }
    }
}
