package map;

import attacks.Stance;
import map.coast.Coast;

import java.util.Set;

public class State {
    private String name;
    private final String abbr;
    private final boolean isCapital;
    private int troops;
    private Stance defStance;
    private Faction faction;
    private Set<Coast> coasts;

    /**
     * Creates a new State.
     * @param name The full name of the state
     * @param abbr The abbreviation of the state's name (e.g. California -> CA)
     * @param isCapital Whether the state is a capital of a faction
     * @param troops The starting troop count for the state
     * @param stance The default defensive stance for the state
     * @param faction The starting faction for the state
     * @param coasts A set of coasts that the state has
     */
    public State(String name, String abbr, boolean isCapital, int troops, Stance stance, Faction faction, Set<Coast> coasts) {
        this.name = name;
        this.abbr = abbr;
        this.isCapital = isCapital;
        this.troops = troops;
        this.defStance = stance; // attack stances are handled elsewhere TODO: say where
        this.faction = faction;
        this.coasts = Set.copyOf(coasts); // immutable way to do this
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

    public boolean isCapital() {
        return this.isCapital;
    }

    // It's a bad idea to change abbreviations because abbreviates are used as keys elsewhere.

    /**
     * Change the number of troops a state has, with the minimum amount being 0.
     * @param num The number of troops to add (or subtract if negative).
     * @return Whether the state has more than 0 troops
     */
    public boolean addTroops(int num) {
        this.troops += num;
        if (this.troops < 0) this.troops = 0;
        return this.troops > 0;
    }

    /**
     * Set the number of troops a state has, no fuss.
     * @param num The new number of troops
     */
    public void setTroops(int num) {
        this.troops = num;
    }

    /**
     * Get the number of troops in a state.
     * @return this.troops
     */
    public int getTroops() {
        return this.troops;
    }

    /**
     * Change a state's defensive stance.
     * @param stance The new defensive stance
     */
    public void setStance(Stance stance) {
        this.defStance = stance;
    }

    /**
     * Get a state's defensive stance.
     * @return The state's defensive stance
     */
    public Stance getStance() {
        return this.defStance;
    }

    public Faction getFaction() {
        return this.faction;
    }

    public void setFaction(Faction faction) {
        this.faction = faction;
    }

    public Set<Coast> getCoasts() {
        return this.coasts;
    }
}
