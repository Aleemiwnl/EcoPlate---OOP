package inventory;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * FoodItem - base class for one grocery item. Implements Expirable.
 * FreshItem and PantryItem EXTEND this class (inheritance).
 * Author: Abdul
 */
public class FoodItem implements Expirable {

    protected String name;
    protected int quantity;
    protected LocalDate expiryDate;

    public FoodItem(String name, int quantity, LocalDate expiryDate) {
        this.name = name;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public LocalDate getExpiryDate() { return expiryDate; }

    // Subclasses OVERRIDE these two (polymorphism)
    public String getCategory() { return "General"; }
    public int getWarningDays() { return 7; }

    @Override
    public long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }

    @Override
    public boolean isExpiringSoon() {
        return daysLeft() <= getWarningDays();
    }

    public String getStatus() {
        if (daysLeft() < 0) {
            return "Expired";
        } else if (isExpiringSoon()) {
            return "Expiring soon";
        }
        return "OK";
    }

    // One line of text to save in inventory.txt
    public String toFileString() {
        return getCategory() + ";" + name + ";" + quantity + ";" + expiryDate;
    }

    // Rebuilds an item from one line of the file (returns null if the line is bad)
    public static FoodItem fromFileString(String line) {
        try {
            String[] p = line.split(";");
            int qty = Integer.parseInt(p[2]);
            LocalDate date = LocalDate.parse(p[3]);
            if (p[0].equals("Fresh")) {
                return new FreshItem(p[1], qty, date);
            }
            return new PantryItem(p[1], qty, date);
        } catch (Exception e) {
            return null;
        }
    }
}
