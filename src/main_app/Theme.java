package main_app;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Theme - shared look and feel for every screen in EcoPlate.
 * Keeping the colours and helper methods in ONE place gives the whole app
 * a consistent design (Design Consistency marks).
 */
public class Theme {

    public static final Color BG = new Color(236, 247, 240);      // pale green background
    public static final Color BUTTON = new Color(178, 235, 200);  // green buttons
    public static final Color DARK = new Color(30, 80, 50);       // dark green text
    public static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 24);
    public static final Font TEXT_FONT = new Font("Arial", Font.PLAIN, 13);

    // Sets size, colour and close behaviour. If a parent screen is given,
    // closing this screen brings the parent back.
    public static void setupFrame(JFrame frame, String title, final JFrame parent, int w, int h) {
        frame.setTitle(title);
        frame.setSize(w, h);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG);
        if (parent == null) {
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        } else {
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    parent.setVisible(true);
                }
            });
        }
    }

    // Hide one screen and show another
    public static void open(JFrame from, JFrame to) {
        from.setVisible(false);
        to.setVisible(true);
    }

    public static JButton button(String text) {
        JButton b = new JButton(text);
        b.setBackground(BUTTON);
        b.setForeground(DARK);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        return b;
    }

    public static JLabel title(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(TITLE_FONT);
        l.setForeground(DARK);
        return l;
    }

    public static JLabel subtitle(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(new Font("Arial", Font.PLAIN, 12));
        l.setForeground(DARK);
        return l;
    }

    // Title + subtitle shown at the top of a screen
    public static JPanel header(String title, String sub) {
        JPanel p = new JPanel(new GridLayout(2, 1));
        p.setBackground(BG);
        p.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        p.add(title(title));
        p.add(subtitle(sub));
        return p;
    }

    // A row of buttons (used at the bottom of screens)
    public static JPanel buttonRow(JButton... buttons) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        p.setBackground(BG);
        for (JButton b : buttons) {
            p.add(b);
        }
        return p;
    }

    // A menu screen: title, subtitle and a vertical list of big buttons
    public static JPanel menuPanel(String title, String sub, JButton... buttons) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(BG);
        p.setBorder(BorderFactory.createEmptyBorder(25, 40, 20, 40));
        JLabel t = title(title);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel s = subtitle(sub);
        s.setAlignmentX(Component.CENTER_ALIGNMENT);
        p.add(t);
        p.add(Box.createVerticalStrut(5));
        p.add(s);
        p.add(Box.createVerticalStrut(25));
        for (JButton b : buttons) {
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            b.setMaximumSize(new Dimension(240, 40));
            b.setPreferredSize(new Dimension(240, 40));
            p.add(b);
            p.add(Box.createVerticalStrut(12));
        }
        return p;
    }

    // Panel for forms: use addRow() to put "label + field" rows in it
    public static JPanel formPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(BG);
        p.setBorder(BorderFactory.createEmptyBorder(5, 30, 5, 30));
        return p;
    }

    public static void addRow(JPanel p, int row, String label, JComponent field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = row;
        c.insets = new Insets(6, 10, 6, 10);
        c.anchor = GridBagConstraints.WEST;
        JLabel l = new JLabel(label);
        l.setForeground(DARK);
        l.setFont(TEXT_FONT);
        p.add(l, c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        p.add(field, c);
    }

    // Table whose cells cannot be edited by the user
    public static DefaultTableModel readOnlyModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
    }

    public static JTable table(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setRowHeight(22);
        t.setFillsViewportHeight(true);
        t.setSelectionBackground(BUTTON);
        t.setSelectionForeground(DARK);
        t.getTableHeader().setBackground(BUTTON);
        t.getTableHeader().setForeground(DARK);
        return t;
    }

    // Search bar used above the tables: label + text box + Search + Show All
    public static JPanel searchBar(String label, JTextField field, JButton search, JButton showAll) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        p.setBackground(BG);
        JLabel l = new JLabel(label);
        l.setForeground(DARK);
        p.add(l);
        p.add(field);
        p.add(search);
        p.add(showAll);
        return p;
    }
}
