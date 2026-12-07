package main_app;

import javax.swing.SwingUtilities;

/**
 * App - the ONE class that launches the whole EcoPlate project.
 * Press Run in NetBeans (Main Class = main_app.App) to start.
 */
public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainMenu().setVisible(true);
            }
        });
    }
}
