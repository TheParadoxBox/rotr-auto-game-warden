package map;

import map.coast.Coast;

import java.util.*;

public class GameMap {
    // Get a State by its abbr
    private final Map<String, State> states = new HashMap<>();
    // Adjacency lists
    private Map<State, Set<State>> adj = new HashMap<>();
    // Get a Faction by its abbr
    private Map<String, Faction> factions = new HashMap<>();
    // Faction state lists
    // Could get these on the fly in O(N) where N=states.size, but this runs in O(1)
    private Map<Faction, Set<State>> factionStates = new HashMap<>();
    // State coast lists (thanks NY for making it so this has to be a map of State -> Coast)
    private Map<State, Set<Coast>> stateCoasts = new HashMap<>();
    // Coast state lists
    private Map<Coast, Set<State>> coastStates = new HashMap<>();

    /**
     * Add a state to the map. If already present, do nothing.
     * @param state The state to add
     */
    public void addState(State state) {
        // add state to states and adjacency maps
        states.putIfAbsent(state.getAbbr(), state);
        adj.putIfAbsent(state, new HashSet<>());

        // add faction to factions map
        factions.putIfAbsent(state.getFaction().getAbbr(), state.getFaction());

        // add state to factionStates map
        factionStates.putIfAbsent(state.getFaction(), new HashSet<>());
        factionStates.get(state.getFaction()).add(state);

        // add state to stateCoasts map
        stateCoasts.putIfAbsent(state, new HashSet<>());

        for (Coast coast : state.getCoasts()) {
            // add coasts to stateCoasts entry
            stateCoasts.get(state).add(coast);

            //add coast to coastStates map
            coastStates.putIfAbsent(coast, new HashSet<>());
            coastStates.get(coast).add(state);
        }
    }

    /**
     * Makes two states neighbors (bidirectionally). Adds them if not added already.
     * @param a The first state
     * @param b The second state
     */
    public void addNeighbor(State a, State b) {
        addState(a);
        addState(b);
        adj.get(a).add(b);
        adj.get(b).add(a);
    }

    /**
     * Returns an (unmodifiable) set of a state's neighbors.
     * @param state The state to get the neighbors of
     * @return The state's neighbors
     */
    public Set<State> getNeighbors(State state) {
        Set<State> set = adj.get(state);
        if (set == null) return Collections.emptySet();
        return Collections.unmodifiableSet(set);
    }

    /**
     * Check if two states are neighbors.
     * @param a The first state
     * @param b The second state
     * @return Whether the two states are neighbors
     */
    public boolean checkNeighbors(State a, State b) {
        // All borders are bidirectional so we only have to check this once
        return adj.get(a).contains(b);
    }

    /**
     * Get the coasts of a state.
     * @param state The state to get the coasts of
     * @return The state's coasts
     */
    public Set<Coast> getCoasts(State state) {
        return stateCoasts.get(state);
    }

    /**
     * Checks all of state A's coasts to see if they contain state B. If so, return true.
     * @param a The first state
     * @param b The second state
     * @return Whether the states share a coast
     */
    public boolean checkSharedCoast(State a, State b) {
        for (Coast coast : a.getCoasts()) {
            if (coastStates.get(coast).contains(b)) return true;
        }
        return false;
    }

    /**
     * Lookup; return state according to abbreviation
     * @param abbr The state's abbreviation (e.g. CA for California)
     * @return The state as a State object
     */
    public State getState(String abbr) {
        return states.get(abbr);
    }

    /**
     * Get a set of every state.
     * @return An unmodifiable Set containing every State
     */
    public Set<State> getAllStates() {
        return Collections.unmodifiableSet(adj.keySet());
    }

    public Faction getFaction(String abbr) {
        return factions.get(abbr);
    }

    public Set<Faction> getAllFactions() {
        return Collections.unmodifiableSet(factionStates.keySet());
    }

    /**
     * Get a faction's states.
     * @param faction The faction to get the states of
     * @return The states that belong to the faction
     */
    public Set<State> getStatesOfFaction(Faction faction) {
        return factionStates.get(faction);
    }
}
