package ooodriver;

import java.util.ArrayList;

public class MedalRepository {

    private ArrayList<CoreMedal> medals = new ArrayList<>();

    public void addMedal(CoreMedal medal) {
        medals.add(medal);
    }

    public CoreMedal findByName(String name) {
        for (int i = 0; i < medals.size(); i++) {
            if (medals.get(i).getName().equalsIgnoreCase(name)) {
                return medals.get(i);
            }
        }
        return null;
    }

    public ArrayList<CoreMedal> findBySlot(CoreMedal.SlotType slotType) {
        ArrayList<CoreMedal> result = new ArrayList<>();
        for (int i = 0; i < medals.size(); i++) {
            if (medals.get(i).getSlotType() == slotType) {
                result.add(medals.get(i));
            }
        }
        return result;
    }

    public ArrayList<CoreMedal> getAllMedals() {
        return medals;
    }
}
