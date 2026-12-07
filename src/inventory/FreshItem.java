package inventory;

import java.time.LocalDate;

/**
 * FreshItem - fresh food (milk, veg, meat). Goes off quickly,
 * so we warn 3 days before expiry.
 * Author: Abdul
 */
public class FreshItem extends FoodItem {

    public FreshItem(String name, int quantity, LocalDate expiryDate) {
        super(name, quantity, expiryDate);
    }

    @Override
    public String getCategory() { return "Fresh"; }

    @Override
    public int getWarningDays() { return 3; }
}
