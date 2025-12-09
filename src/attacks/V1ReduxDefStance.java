package attacks;

public enum V1ReduxDefStance implements Stance {
    HOLD("Hold"),
    GUERRILLA("Guerrilla"),
    ENTRENCH("Entrench");

    private final String text;

    V1ReduxDefStance(String text) {
        this.text = text;
    }

    public int num() {
        return this.ordinal();
    }

    @Override
    public String toString() {
        return text;
    }
}
