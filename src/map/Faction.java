package map;

public class Faction {
    private String name;
    private final String abbr;
    private String color;

    /**
     * Creates a new Faction.
     * @param name The name of the faction
     * @param abbr The abbreviation of the faction's name (e.g. Appalachia -> APP)
     * @param color A hex code representing the faction's map color
     */
    public Faction(String name, String abbr, String color) {
        this.name = name;
        this.abbr = abbr;
        this.color = color;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAbbr() {
        return this.abbr;
    }

    // It's a bad idea to change abbreviations because abbreviates are used as keys elsewhere.

    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
