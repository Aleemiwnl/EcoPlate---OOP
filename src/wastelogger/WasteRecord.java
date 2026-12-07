package wastelogger;

import java.time.LocalDate;

/**
 * WasteRecord - ABSTRACT base class for one thrown-away food entry.
 * FreshWaste, CookedWaste and PackagedWaste extend it and each have
 * a different cost per kg (inheritance + polymorphism).
 * Author: [Third team member]
 */
public abstract class WasteRecord {

    protected String itemName;
    protected double kg;
    protected LocalDate date;
    protected String reason;

    public WasteRecord(String itemName, double kg, LocalDate date, String reason) {
        this.itemName = itemName;
        this.kg = kg;
        this.date = date;
        this.reason = reason;
    }

    public String getItemName() { return itemName; }
    public double getKg() { return kg; }
    public LocalDate getDate() { return date; }
    public String getReason() { return reason; }

    public abstract String getCategory();
    public abstract double getCostPerKg();

    public double getEstimatedCost() {
        return kg * getCostPerKg();
    }

    public String toFileString() {
        return getCategory() + ";" + itemName + ";" + kg + ";" + date + ";" + reason;
    }

    // Rebuilds a record from one line of waste.txt (returns null if the line is bad)
    public static WasteRecord fromFileString(String line) {
        try {
            String[] p = line.split(";");
            double kg = Double.parseDouble(p[2]);
            LocalDate date = LocalDate.parse(p[3]);
            if (p[0].equals("Fresh")) {
                return new FreshWaste(p[1], kg, date, p[4]);
            } else if (p[0].equals("Cooked")) {
                return new CookedWaste(p[1], kg, date, p[4]);
            }
            return new PackagedWaste(p[1], kg, date, p[4]);
        } catch (Exception e) {
            return null;
        }
    }
}
