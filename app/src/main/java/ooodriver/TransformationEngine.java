package ooodriver;

import java.util.ArrayList;

public class TransformationEngine {
    private final OOODriver driver;
    private final OScanner scanner;
    private final ComboCatalogue catalogue;

    private ArrayList<TransformationResult> scanHistory = new ArrayList<>();

    public TransformationEngine(OOODriver driver, OScanner scanner, ComboCatalogue catalogue) {
        this.driver    = driver;
        this.scanner   = scanner;
        this.catalogue = catalogue;
    }

    public void transform() {
        System.out.println("\nOOO Driver Scan");
        System.out.println("Loadout saat ini:" + driver.getSlotStatus());

        if (!driver.tilt()) {
            scanHistory.add(new TransformationResult("INVALID", "Slot belum lengkap"));
            return;
        }

        CoreMedal head = driver.getMedalInSlot(CoreMedal.SlotType.HEAD);
        CoreMedal arms = driver.getMedalInSlot(CoreMedal.SlotType.ARMS);
        CoreMedal legs = driver.getMedalInSlot(CoreMedal.SlotType.LEGS);
        String signature = head.getName() + "|" + arms.getName() + "|" + legs.getName();

        ComboRule match = catalogue.findCombo(head, arms, legs);

        scanner.scan(driver);

        if (match != null) {
            scanHistory.add(new TransformationResult("FULL_COMBO", match.getComboName()));
        } else {
            scanHistory.add(new TransformationResult("INVALID", "Kombinasi tidak valid: " + head.getName() + "/" + arms.getName() + "/" + legs.getName()));
        }

        System.out.println();
    }

    public void printScanHistory() {
        System.out.println("\nHistory Scan");
        if (scanHistory.size() == 0) {
            System.out.println("  (belum ada medal yang di scan)");
        } else {
            for (int i = 0; i < scanHistory.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + scanHistory.get(i));
            }
        }
    }

    public OOODriver getDriver() { 
        return driver; 
    }
}
