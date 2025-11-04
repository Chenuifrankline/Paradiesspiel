package de.ostfalia.prog.ws25;

import java.util.List;

public class StartFeld extends Feld{

	public StartFeld(List<Figur> figur) {
		super(0, figur);
	}

	@Override
	public int positionimBrett(int gewürfeld, int figure) {
		return 0;		
	}

}
