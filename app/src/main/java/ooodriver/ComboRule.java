package ooodriver;

public class ComboRule {

    private final String comboName;
    private final String headMedalName;
    private final String armsMedalName;
    private final String legsMedalName;
    private final String chant;

    public ComboRule(String comboName, String headMedalName, String armsMedalName, String legsMedalName, String chant) {
        this.comboName     = comboName;
        this.headMedalName = headMedalName;
        this.armsMedalName = armsMedalName;
        this.legsMedalName = legsMedalName;
        this.chant         = chant;
    }

    public boolean matches(CoreMedal head, CoreMedal arms, CoreMedal legs) {
        return headMedalName.equalsIgnoreCase(head.getName())
            && armsMedalName.equalsIgnoreCase(arms.getName())
            && legsMedalName.equalsIgnoreCase(legs.getName());
    }

    public String getComboName() { 
        return comboName; 
    }

    public String getChant() { 
        return chant; 
    }
}
