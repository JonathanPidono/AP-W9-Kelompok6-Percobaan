package ooodriver;

public class OScanner {

    private final ComboCatalogue catalogue;
    private String lastScanSignature = null;

    public OScanner(ComboCatalogue catalogue) {
        this.catalogue = catalogue;
    }

    public void scan(OOODriver driver) {
        if (!driver.isFull()) {
            System.out.println("Invalid, tidak bisa scan! Belum semua slot terisi.");
            System.out.print(driver.getSlotStatus());
            return;
        }
        if (!driver.isTilted()) {
            System.out.println("Invalid, tidak bisa scan! Tilt driver dulu sebelum scan.");
            return;
        }

        CoreMedal head = driver.getMedalInSlot(CoreMedal.SlotType.HEAD);
        CoreMedal arms = driver.getMedalInSlot(CoreMedal.SlotType.ARMS);
        CoreMedal legs = driver.getMedalInSlot(CoreMedal.SlotType.LEGS);

        String signature = head.getName() + "|" + arms.getName() + "|" + legs.getName();

        if (signature.equals(lastScanSignature)) {
            System.out.println("Scanning Charge!");
            return;
        }

        lastScanSignature = signature;

        ComboRule match = catalogue.findCombo(head, arms, legs);

        if (match != null) {
            System.out.println("Full Combo:" + match.getComboName());
            System.out.println(match.getChant());
        } else {
            System.out.println("Invalid, kombinasi medal tidak sesuai tabel combo resmi");
            System.out.println("  HEAD: " + head.getName() + " | ARMS: " + arms.getName() + " | LEGS: " + legs.getName());
            System.out.println("Gantikan medalnya agar dapat membuat combo yang valid");
        }
    }

    public void resetScanMemory() {
        lastScanSignature = null;
    }
}
