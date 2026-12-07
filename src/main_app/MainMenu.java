package main_app;

import inventory.InventoryMenu;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import mealplanner.MealPlannerMenu;
import wastelogger.WasteMenu;

/**
 * MainMenu - the landing page that connects all three sections.
 */
public class MainMenu extends JFrame {

    public MainMenu() {
        Theme.setupFrame(this, "EcoPlate", null, 460, 420);
        setLayout(new BorderLayout());

        JButton inventoryBtn = Theme.button("Inventory Tracker");
        JButton mealBtn = Theme.button("Meal Planner");
        JButton wasteBtn = Theme.button("Waste Logger");
        JButton exitBtn = Theme.button("Exit EcoPlate");

        add(Theme.menuPanel("EcoPlate", "Reduce food waste, one meal at a time",
                inventoryBtn, mealBtn, wasteBtn, exitBtn), BorderLayout.CENTER);

        inventoryBtn.addActionListener(e -> Theme.open(this, new InventoryMenu(this)));
        mealBtn.addActionListener(e -> Theme.open(this, new MealPlannerMenu(this)));
        wasteBtn.addActionListener(e -> Theme.open(this, new WasteMenu(this)));
        exitBtn.addActionListener(e -> System.exit(0));
    }
}
