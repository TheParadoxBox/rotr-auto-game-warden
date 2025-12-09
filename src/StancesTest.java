import attacks.V1ReduxAtkStance;
import attacks.V1ReduxDefStance;
import attacks.Stance;

import java.util.Arrays;

void main() {
    Stance aStance = V1ReduxAtkStance.SHOCK;
    System.out.println(Arrays.toString(V1ReduxAtkStance.values()));
    System.out.println(Arrays.toString(V1ReduxDefStance.values()));
    System.out.println(aStance + " num: " + aStance.num());
    System.out.println(V1ReduxDefStance.ENTRENCH.name());
}
