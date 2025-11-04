package de.ostfalia.prog.ws25;

import java.util.List;

public class StandardFelde extends Feld{

	public StandardFelde(int position, List<Figur> figur) {
		super(position, figur); 
	}

	@Override
	public int positionimBrett(int gewürfeld, int figure) {
		return gewürfeld;
		// TODO Auto-generated method stub
		
	}

}
