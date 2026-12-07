package inventory;

import java.awt.BorderLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import main_app.Theme;

/**
 * AddItemForm - form to add a new grocery item (name, quantity, type, expiry).
 * Author: Abdul
 */
public class AddItemForm extends JFrame {

    private JTextField nameField = new JTextField(15);
    private JTextField qtyField = new JTextField(15);
    private JTextField dateField = new JTextField(LocalDate.now().plusDays(5).toString(), 15);
    private JComboBox<String> typeBox = new JComboBox<String>(new String[]{"Fresh", "Pantry"});

    public AddItemForm(JFrame parent) {
        Theme.setupFrame(this, "Add Item", parent, 440, 400);
        setLayout(new BorderLayout());
        add(Theme.header("Add Grocery Item", "EcoPlate - Inventory Tracker"), BorderLayout.NORTH);

        JPanel form = Theme.formPanel();
        Theme.addRow(form, 0, "Item name:", nameField);
        Theme.addRow(form, 1, "Quantity:", qtyField);
        Theme.addRow(form, 2, "Type:", typeBox);
        Theme.addRow(form, 3, "Expiry (yyyy-MM-dd):", dateField);
        add(form, BorderLayout.CENTER);

        JButton saveBtn = Theme.button("Save Item");
        JButton backBtn = Theme.button("Back");
        add(Theme.buttonRow(saveBtn, backBtn), BorderLayout.SOUTH);

        saveBtn.addActionListener(e -> saveItem());
        backBtn.addActionListener(e -> dispose());
    }

    private void saveItem() {
        // Remove ; and , so they cannot break our save file
        String name = nameField.getText().trim().replace(";", " ").replace(",", " ");
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an item name.");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(qtyField.getText().trim());
            if (qty <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a whole number above 0.");
            return;
        }

        LocalDate expiry;
        try {
            expiry = LocalDate.parse(dateField.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date must look like 2026-12-31.");
            return;
        }

        FoodItem item;
        if (typeBox.getSelectedItem().equals("Fresh")) {
            item = new FreshItem(name, qty, expiry);
        } else {
            item = new PantryItem(name, qty, expiry);
        }
        InventoryManager.getInstance().add(item);

        JOptionPane.showMessageDialog(this, name + " added to your inventory!");
        nameField.setText("");
        qtyField.setText("");
    }
}
