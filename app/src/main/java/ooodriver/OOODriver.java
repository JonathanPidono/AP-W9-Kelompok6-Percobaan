package ooodriver;

public class OOODriver {

    private CoreMedal headSlot = null;
    private CoreMedal armsSlot = null;
    private CoreMedal legsSlot = null;
    private boolean isTilted   = false;

    public boolean insertMedal(CoreMedal medal) {
        if (medal == null) {
            System.out.println("Invalid, Medal tidak boleh null");
            return false;
        }

        CoreMedal.SlotType slot = medal.getSlotType();

        if (slot == CoreMedal.SlotType.HEAD) {
            if (headSlot != null) {
                System.out.println("Invalid, Slot Head sudah terisi");
                return false;
            }
            headSlot = medal;

        } else if (slot == CoreMedal.SlotType.ARMS) {
            if (armsSlot != null) {
                System.out.println("Invalid, Slot Arms sudah terisi");
                return false;
            }
            armsSlot = medal;

        } else if (slot == CoreMedal.SlotType.LEGS) {
            if (legsSlot != null) {
                System.out.println("Invalid, Slot Legs sudah terisi");
                return false;
            }
            legsSlot = medal;
        }

        isTilted = false;
        System.out.println("Driver Medal dimasukkan ke slot " + slot + ": " + medal.getName());
        return true;
    }

    public CoreMedal ejectMedal(CoreMedal.SlotType slotType) {
        CoreMedal ejected = null;

        if (slotType == CoreMedal.SlotType.HEAD) {
            if (headSlot == null) {
                System.out.println("Invalid, Slot HEAD sudah kosong.");
                return null;
            }
            ejected  = headSlot;
            headSlot = null;

        } else if (slotType == CoreMedal.SlotType.ARMS) {
            if (armsSlot == null) {
                System.out.println("Invalid, slot ARMS sudah kosong.");
                return null;
            }
            ejected  = armsSlot;
            armsSlot = null;

        } else if (slotType == CoreMedal.SlotType.LEGS) {
            if (legsSlot == null) {
                System.out.println("Invalid, slot LEGS sudah kosong.");
                return null;
            }
            ejected  = legsSlot;
            legsSlot = null;
        }

        isTilted = false;
        System.out.println("Driver medal dikeluarkan dari slot " + slotType + ": " + ejected.getName());
        return ejected;
    }

    public boolean tilt() {
        if (!isFull()) {
            System.out.println("Invalid, Belum bisa di tilt karena belum semua medol slot dimasukkan");
            System.out.print(getSlotStatus());
            return false;
        }
        isTilted = true;
        System.out.println("OOO Driver telah di tilt, siap di scan");
        return true;
    }

    public boolean isFull()    { 
        return headSlot != null && armsSlot != null && legsSlot != null; 
    }

    public boolean isTilted()  { 
        return isTilted; 
    }

    public CoreMedal getMedalInSlot(CoreMedal.SlotType slotType) {
        if (slotType == CoreMedal.SlotType.HEAD) return headSlot;
        if (slotType == CoreMedal.SlotType.ARMS) return armsSlot;
        if (slotType == CoreMedal.SlotType.LEGS) return legsSlot;
        return null;
    }

    public String getSlotStatus() {
        String head = (headSlot != null) ? headSlot.getName() : "(kosong)";
        String arms = (armsSlot != null) ? armsSlot.getName() : "(kosong)";
        String legs = (legsSlot != null) ? legsSlot.getName() : "(kosong)";
        return "  HEAD : " + head + "\n"
             + "  ARMS : " + arms + "\n"
             + "  LEGS : " + legs + "\n";
    }

    public void reset() {
        headSlot = null;
        armsSlot = null;
        legsSlot = null;
        isTilted = false;
        System.out.println("Driver OOO Driver di-reset. Semua slot dikosongkan.");
    }
}
