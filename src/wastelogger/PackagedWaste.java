package wastelogger;

import java.time.LocalDate;

/** PackagedWaste - packaged and pantry food. Author: [Third team member] */
public class PackagedWaste extends WasteRecord {

    public PackagedWaste(String itemName, double kg, LocalDate date, String reason) {
        super(itemName, kg, date, reason);
    }

    @Override
    public String getCategory() { return "Packaged"; }

    @Override
    public double getCostPerKg() { return 4.0; }
}
