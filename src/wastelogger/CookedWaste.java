package wastelogger;

import java.time.LocalDate;

/** CookedWaste - cooked meals and leftovers. Author: [Third team member] */
public class CookedWaste extends WasteRecord {

    public CookedWaste(String itemName, double kg, LocalDate date, String reason) {
        super(itemName, kg, date, reason);
    }

    @Override
    public String getCategory() { return "Cooked"; }

    @Override
    public double getCostPerKg() { return 8.0; }
}
