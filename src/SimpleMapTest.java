import attacks.V1ReduxDefStance;
import map.Faction;
import map.GameMap;
import map.State;
import map.coast.AmericaCoast;
import map.coast.Coast;

void main() {
    // COAST SETS
    Set<Coast> dumbCoastSet = new HashSet<>();
    dumbCoastSet.add(AmericaCoast.ATLANTIC);

    Set<Coast> emptyCoastSet = new HashSet<>();

    // FACTIONS
    Faction NorthernNewEngland = new Faction("Northern New England", "NNE", "#00FF00");
    Faction SouthernNewEngland = new Faction("Southern New England", "SNE", "#00FFFF");

    // STATES IN NNE
    State Maine = new State("Maine", "ME", false, 14, V1ReduxDefStance.HOLD, NorthernNewEngland, dumbCoastSet);
    State NewHampshire = new State("New Hampshire", "NH", true, 14, V1ReduxDefStance.GUERRILLA, NorthernNewEngland, dumbCoastSet);
    State Vermont = new State("Vermont", "VT", false, 6, V1ReduxDefStance.ENTRENCH, NorthernNewEngland, emptyCoastSet);

    // STATES IN SNE
    State Massachusetts = new State("Massachusetts", "MA", true, 71, V1ReduxDefStance.HOLD, SouthernNewEngland, dumbCoastSet);
    State Connecticut = new State("Connecticut", "CT", false, 36, V1ReduxDefStance.GUERRILLA, SouthernNewEngland, dumbCoastSet);
    State RhodeIsland = new State("Rhode Island", "RI", false, 11, V1ReduxDefStance.ENTRENCH, SouthernNewEngland, dumbCoastSet);

    // INITIALIZE GAMEMAP + ADD STATES
    GameMap NewEngland = new GameMap();

    NewEngland.addNeighbor(Maine, NewHampshire);

    NewEngland.addNeighbor(NewHampshire, Vermont);
    NewEngland.addNeighbor(NewHampshire, Massachusetts);

    NewEngland.addNeighbor(Vermont, Massachusetts);

    NewEngland.addNeighbor(Massachusetts, RhodeIsland);
    NewEngland.addNeighbor(Massachusetts, Connecticut);

    NewEngland.addNeighbor(Connecticut, RhodeIsland);

    // CHECKS ----------------------------------------------------------------------------------------------------------

    // NEIGHBOR CHECKS
    boolean NHVTNeighbors = NewEngland.checkNeighbors(NewHampshire, Vermont);
    System.out.println("Are NH and VT neighbors? " + NHVTNeighbors);
    boolean NHRINeighbors = NewEngland.checkNeighbors(NewHampshire, RhodeIsland);
    System.out.println("Are NH and RI neighbors? " + NHRINeighbors);

    Set<State> NHNeighbors = NewEngland.getNeighbors(NewHampshire);
    String NHNeighborsFancy = "";
    for (State state : NHNeighbors) {
        NHNeighborsFancy += " " + state.getAbbr();
    }
    System.out.println("What states neighbor NH?" + NHNeighborsFancy);

    // COAST CHECKS
    boolean MEVTSharedCoast = NewEngland.checkSharedCoast(NewHampshire, Vermont);
    System.out.println("Do ME and VT share a coast? " + MEVTSharedCoast);
    boolean RICTSharedCoast = NewEngland.checkSharedCoast(RhodeIsland, Connecticut);
    System.out.println("Do RI and CT share a coast? " + RICTSharedCoast);

    Set<Coast> NHCoasts = NewEngland.getCoasts(NewHampshire);
    String NHCoastsFancy = "";
    for (Coast coast : NHCoasts) {
        NHCoastsFancy += " " + coast;
    }
    System.out.println("What coasts does NH have?" + NHCoastsFancy);

    Set<Coast> VTCoasts = NewEngland.getCoasts(Vermont);
    String VTCoastsFancy = "";
    for (Coast coast : VTCoasts) {
        VTCoastsFancy += " " + coast;
    }
    System.out.println("What coasts does VT have?" + VTCoastsFancy);

    State MALookup = NewEngland.getState("MA");
    System.out.println("What state is MA? " + MALookup.getName());

    Set<State> AllStates = NewEngland.getAllStates();
    String AllStatesFancy = "";
    for (State state : AllStates) {
        AllStatesFancy += " " + state.getAbbr();
    }
    System.out.println("What are all the states in NE?" + AllStatesFancy);

    Faction NNELookup = NewEngland.getFaction("NNE");
    System.out.println("What faction is NNE? " + NNELookup.getName());
    System.out.println("What color is NNE? " + NNELookup.getColor());

    // at this point I decided everything worked :)
}