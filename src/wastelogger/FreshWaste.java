package wastelogger;

import java.time.LocalDate;

/** FreshWaste - fresh food such as fruit, veg and meat. Author: [Third team member] */
public class FreshWaste extends WasteRecord {

    public FreshWaste(String itemName, double kg, LocalDate date, String reason) {
        super(itemName, kg, date, reason);
    }

    @Override
    public String getCategory() { return "Fresh"; }

    @Override
    public double getCostPerKg() { return 6.0; }
}
