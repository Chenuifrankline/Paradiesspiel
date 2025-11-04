package de.ostfalia.prog.ws25;

import java.util.List;

public class ParadiseFeld extends Feld {

    public ParadiseFeld(int position, List<Figur> figur) {
        super(position, figur);
    }

    @Override
    public int positionimBrett(int gewuerfelt, int figurPosition) {
        // Das Paradies hat keine zusätzliche Logik mehr
        return 63;
    }
}
