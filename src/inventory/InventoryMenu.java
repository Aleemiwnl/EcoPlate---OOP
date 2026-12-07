package inventory;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import main_app.Theme;

/**
 * InventoryMenu - landing screen for the Inventory Tracker section.
 * Author: Abdul
 */
public class InventoryMenu extends JFrame {

    public InventoryMenu(JFrame parent) {
        Theme.setupFrame(this, "Inventory Tracker", parent, 460, 380);
        setLayout(new BorderLayout());

        JButton addBtn = Theme.button("Add Item");
        JButton viewBtn = Theme.button("View Items");
        JButton backBtn = Theme.button("Back to Main Menu");

        add(Theme.menuPanel("Inventory Tracker", "EcoPlate - Section 1", addBtn, viewBtn, backBtn),
                BorderLayout.CENTER);

        addBtn.addActionListener(e -> Theme.open(this, new AddItemForm(this)));
        viewBtn.addActionListener(e -> Theme.open(this, new ViewItemsForm(this)));
        backBtn.addActionListener(e -> dispose());
    }
}
