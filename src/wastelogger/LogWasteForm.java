package wastelogger;

import java.awt.BorderLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import main_app.Theme;

/** LogWasteForm - form to log food that was thrown away. Author: [Third team member] */
public class LogWasteForm extends JFrame {

    private JTextField itemField = new JTextField(15);
    private JTextField kgField = new JTextField(15);
    private JTextField dateField = new JTextField(LocalDate.now().toString(), 15);
    private JComboBox<String> typeBox = new JComboBox<String>(new String[]{"Fresh", "Cooked", "Packaged"});
    private JComboBox<String> reasonBox = new JComboBox<String>(
            new String[]{"Expired", "Leftovers", "Spoiled", "Cooked too much", "Other"});

    public LogWasteForm(JFrame parent) {
        Theme.setupFrame(this, "Log Waste", parent, 440, 460);
        setLayout(new BorderLayout());
        add(Theme.header("Log Wasted Food", "EcoPlate - Waste Logger"), BorderLayout.NORTH);

        JPanel form = Theme.formPanel();
        Theme.addRow(form, 0, "Food item:", itemField);
        Theme.addRow(form, 1, "Weight (kg):", kgField);
        Theme.addRow(form, 2, "Food type:", typeBox);
        Theme.addRow(form, 3, "Reason:", reasonBox);
        Theme.addRow(form, 4, "Date (yyyy-MM-dd):", dateField);
        add(form, BorderLayout.CENTER);

        JButton saveBtn = Theme.button("Save Record");
        JButton backBtn = Theme.button("Back");
        add(Theme.buttonRow(saveBtn, backBtn), BorderLayout.SOUTH);

        saveBtn.addActionListener(e -> saveRecord());
        backBtn.addActionListener(e -> dispose());
    }

    private void saveRecord() {
        String item = itemField.getText().trim().replace(";", " ");
        if (item.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the food item.");
            return;
        }

        double kg;
        try {
            kg = Double.parseDouble(kgField.getText().trim());
            if (kg <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Weight must be a number above 0 (e.g. 0.5).");
            return;
        }

        LocalDate date;
        try {
            date = LocalDate.parse(dateField.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date must look like 2026-12-31.");
            return;
        }

        String reason = (String) reasonBox.getSelectedItem();
        String type = (String) typeBox.getSelectedItem();
        WasteRecord record;
        if (type.equals("Fresh")) {
            record = new FreshWaste(item, kg, date, reason);
        } else if (type.equals("Cooked")) {
            record = new CookedWaste(item, kg, date, reason);
        } else {
            record = new PackagedWaste(item, kg, date, reason);
        }
        WasteManager.getInstance().add(record);

        JOptionPane.showMessageDialog(this, "Waste record saved.");
        itemField.setText("");
        kgField.setText("");
    }
}
