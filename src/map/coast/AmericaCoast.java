package map.coast;

public enum AmericaCoast implements Coast {
    ATLANTIC("Atlantic"),
    PACIFIC("Pacific"),
    GREAT_LAKES("Great Lakes");

    private final String text;

    AmericaCoast(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}
