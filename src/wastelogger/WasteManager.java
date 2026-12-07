package wastelogger;

import java.io.*;
import java.util.ArrayList;

/**
 * WasteManager - holds the ArrayList of WasteRecords, does Add / Search / Delete,
 * saves to waste.txt and works out the totals and "waste score".
 * Author: [Third team member]
 */
public class WasteManager {

    private static final String FILE_NAME = "waste.txt";
    private static WasteManager instance;
    private ArrayList<WasteRecord> records = new ArrayList<WasteRecord>();

    public static WasteManager getInstance() {
        if (instance == null) {
            instance = new WasteManager();
        }
        return instance;
    }

    private WasteManager() {
        load();
    }

    public ArrayList<WasteRecord> getAll() {
        return records;
    }

    public void add(WasteRecord r) {
        records.add(r);
        save();
    }

    public void remove(WasteRecord r) {
        records.remove(r);
        save();
    }

    // Search by item name or reason
    public ArrayList<WasteRecord> search(String text) {
        ArrayList<WasteRecord> found = new ArrayList<WasteRecord>();
        for (WasteRecord r : records) {
            if (r.getItemName().toLowerCase().contains(text.toLowerCase())
                    || r.getReason().toLowerCase().contains(text.toLowerCase())) {
                found.add(r);
            }
        }
        return found;
    }

    public double getTotalKg() {
        double total = 0;
        for (WasteRecord r : records) {
            total += r.getKg();
        }
        return total;
    }

    public double getTotalCost() {
        double total = 0;
        for (WasteRecord r : records) {
            total += r.getEstimatedCost();   // polymorphism: each type has its own cost
        }
        return total;
    }

    // Waste score: 100 = no waste. Every kg wasted costs 5 points.
    public int getScore() {
        int score = (int) Math.round(100 - getTotalKg() * 5);
        return Math.max(0, score);
    }

    public String getRating() {
        int score = getScore();
        if (score >= 80) {
            return "Excellent - you are a food waste hero!";
        } else if (score >= 50) {
            return "Good - a few small changes will help.";
        }
        return "Needs work - try planning meals around expiring food.";
    }

    public void save() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (WasteRecord r : records) {
                out.println(r.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Could not save waste records: " + e.getMessage());
        }
    }

    public void load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                WasteRecord r = WasteRecord.fromFileString(line);
                if (r != null) {
                    records.add(r);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load waste records: " + e.getMessage());
        }
    }
}
