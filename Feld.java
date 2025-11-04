package de.ostfalia.prog.ws25;

import java.util.List;

public abstract class Feld {
	protected int position;
	protected List<Figur> figur;

	public Feld(int position, List<Figur> figur) {
		this.position = position;
		this.figur = figur;
	}

	public List<Figur> getFigur() {
		return figur;
	}

	public void setFigur(List<Figur> figur) {
		this.figur = figur;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public abstract int positionimBrett(int gewürfeld, int figureAtuelPosition);

}