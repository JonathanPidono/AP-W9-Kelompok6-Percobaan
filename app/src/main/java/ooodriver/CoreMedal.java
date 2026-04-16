package ooodriver;

public class CoreMedal {

    public enum SlotType {
        HEAD, ARMS, LEGS
    }

    private final String name;
    private final SlotType slotType;

    public CoreMedal(String name, SlotType slotType) {
        this.name = name;
        this.slotType = slotType;
    }

    public String getName() { 
        return name; 
    }
    public SlotType getSlotType() { 
        return slotType; 
    }
}