package attacks;

public enum V1ReduxAtkStance implements Stance {
    ASSAULT("Assault"),
    RAID("Raid"),
    SHOCK("Shock");

    private final String text;

    V1ReduxAtkStance(String text) {
        this.text = text;
    }

    public int num() {
        return ordinal();
    }

    @Override
    public String toString() {
        return text;
    }
}
