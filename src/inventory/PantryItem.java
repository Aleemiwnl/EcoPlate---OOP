package inventory;

import java.time.LocalDate;

/**
 * PantryItem - long-life food (pasta, rice, tins). Warn 14 days before expiry.
 * Author: Abdul
 */
public class PantryItem extends FoodItem {

    public PantryItem(String name, int quantity, LocalDate expiryDate) {
        super(name, quantity, expiryDate);
    }

    @Override
    public String getCategory() { return "Pantry"; }

    @Override
    public int getWarningDays() { return 14; }
}
