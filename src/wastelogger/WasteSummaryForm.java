package wastelogger;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import main_app.Theme;

/** WasteSummaryForm - totals, money wasted and the waste score. Author: [Third team member] */
public class WasteSummaryForm extends JFrame {

    public WasteSummaryForm(JFrame parent) {
        Theme.setupFrame(this, "Waste Summary", parent, 460, 420);
        setLayout(new BorderLayout());
        add(Theme.header("Waste Summary", "EcoPlate - Waste Logger"), BorderLayout.NORTH);

        WasteManager manager = WasteManager.getInstance();

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(Theme.BG);
        center.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        center.add(makeLabel("Records logged: " + manager.getAll().size()));
        center.add(makeLabel(String.format("Total food wasted: %.1f kg", manager.getTotalKg())));
        center.add(makeLabel(String.format("Estimated money lost: \u20AC%.2f", manager.getTotalCost())));
        center.add(Box.createVerticalStrut(15));
        center.add(makeLabel("Waste Score (100 = no waste):"));

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(manager.getScore());
        bar.setStringPainted(true);
        bar.setString(manager.getScore() + " / 100");
        bar.setForeground(manager.getScore() >= 50 ? new Color(60, 160, 90) : new Color(210, 90, 60));
        center.add(bar);
        center.add(Box.createVerticalStrut(15));
        center.add(makeLabel(manager.getRating()));
        add(center, BorderLayout.CENTER);

        JButton backBtn = Theme.button("Back");
        add(Theme.buttonRow(backBtn), BorderLayout.SOUTH);
        backBtn.addActionListener(e -> dispose());
    }

    private JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Arial", Font.BOLD, 14));
        l.setForeground(Theme.DARK);
        l.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        return l;
    }
}
