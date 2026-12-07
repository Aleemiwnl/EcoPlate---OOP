package wastelogger;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import main_app.Theme;

/** ViewWasteForm - table of waste records with search and delete. Author: [Third team member] */
public class ViewWasteForm extends JFrame {

    private WasteManager manager = WasteManager.getInstance();
    private DefaultTableModel model = Theme.readOnlyModel("Date", "Item", "Type", "Kg", "Reason", "Est. Cost (\u20AC)");
    private JTable table = Theme.table(model);
    private JTextField searchField = new JTextField(14);
    private ArrayList<WasteRecord> shown = new ArrayList<WasteRecord>();

    public ViewWasteForm(JFrame parent) {
        Theme.setupFrame(this, "View Waste Records", parent, 720, 460);
        setLayout(new BorderLayout());
        add(Theme.header("Waste Records", "EcoPlate - Waste Logger"), BorderLayout.NORTH);

        JButton searchBtn = Theme.button("Search");
        JButton showAllBtn = Theme.button("Show All");
        JPanel center = new JPanel(new BorderLayout());
        center.add(Theme.searchBar("Item / reason:", searchField, searchBtn, showAllBtn), BorderLayout.NORTH);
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

    private void refresh(ArrayList<WasteRecord> list) {
        shown = new ArrayList<WasteRecord>(list);
        model.setRowCount(0);
        for (WasteRecord r : shown) {
            model.addRow(new Object[]{r.getDate(), r.getItemName(), r.getCategory(), r.getKg(),
                r.getReason(), String.format("%.2f", r.getEstimatedCost())});
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Click a record in the table first.");
            return;
        }
        WasteRecord r = shown.get(row);
        int answer = JOptionPane.showConfirmDialog(this, "Delete the record for " + r.getItemName() + "?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            manager.remove(r);
            refresh(manager.getAll());
        }
    }
}
