package wastelogger;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import main_app.Theme;

/** WasteMenu - landing screen for the Waste Logger section. Author: [Third team member] */
public class WasteMenu extends JFrame {

    public WasteMenu(JFrame parent) {
        Theme.setupFrame(this, "Waste Logger", parent, 460, 420);
        setLayout(new BorderLayout());

        JButton logBtn = Theme.button("Log Waste");
        JButton viewBtn = Theme.button("View Records");
        JButton summaryBtn = Theme.button("Waste Summary");
        JButton backBtn = Theme.button("Back to Main Menu");

        add(Theme.menuPanel("Waste Logger", "EcoPlate - Section 3", logBtn, viewBtn, summaryBtn, backBtn),
                BorderLayout.CENTER);

        logBtn.addActionListener(e -> Theme.open(this, new LogWasteForm(this)));
        viewBtn.addActionListener(e -> Theme.open(this, new ViewWasteForm(this)));
        summaryBtn.addActionListener(e -> Theme.open(this, new WasteSummaryForm(this)));
        backBtn.addActionListener(e -> dispose());
    }
}
