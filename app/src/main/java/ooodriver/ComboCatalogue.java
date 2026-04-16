package ooodriver;

import java.util.ArrayList;

public class ComboCatalogue {
    
    private ArrayList<ComboRule> rules = new ArrayList<>();

    public ComboCatalogue() {
        rules.add(new ComboRule("Tatoba",     "Taka",     "Tora",     "Batta",   "Ta-To-Ba! Tatoba! Ta-To-Ba!"));
        rules.add(new ComboRule("Gatakiriba", "Kuwagata", "Kamakiri", "Batta",   "Gata-Kiri-Ba! Gatakiriba!"));
        rules.add(new ComboRule("Latorartar", "Lion",     "Tora",     "Cheetah", "Ra-To-Ra! Latorartar!"));
        rules.add(new ComboRule("Sagohzo",    "Sai",      "Gorilla",  "Zou",     "Sa-Go-Zo! Sagohzo!"));
        rules.add(new ComboRule("Shauta",     "Shachi",   "Unagi",    "Tako",    "Sha-Uta! Shauta!"));
        rules.add(new ComboRule("Tajadol",    "Taka",     "Kujaku",   "Condor",  "Ta-Ja-Do! Tajadol!"));
        rules.add(new ComboRule("Putotyra",   "Ptera",    "Tricera",  "Tyranno", "Puto-Tyra! Putotyra!"));
        rules.add(new ComboRule("Burakawani", "Cobra",    "Kame",     "Wani",    "Bura-Kawani! Burakawani!"));
    }

    public ComboRule findCombo(CoreMedal head, CoreMedal arms, CoreMedal legs) {
        for (int i = 0; i < rules.size(); i++) {
            if (rules.get(i).matches(head, arms, legs)) {
                return rules.get(i);
            }
        }
        return null;
    }

    public ArrayList<ComboRule> getAllRules() { 
        return rules; 
    }
}
