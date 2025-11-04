package de.ostfalia.prog.ws25;

import java.util.List;

import de.ostfalia.prog.ws25.enums.EreignisTyp;

public class Ereignisfeld extends Feld {

	private EreignisTyp typ;

	public Ereignisfeld(int position, EreignisTyp type, List<Figur> figur) {
		super(position, figur);
		this.typ = type;
	}

	@Override
	public int positionimBrett(int gewuerfelt, int figureAktuell) {
		int neuePos = figureAktuell;

		switch (typ) {

		case BRUECKE:
			if (figureAktuell == 4 && gewuerfelt == 2) {
				neuePos = 12;
			} else if (figureAktuell == 4 && gewuerfelt == 5) {
				neuePos = 15;
			} else if (figureAktuell == 15 && gewuerfelt == 9) {
				neuePos = 12;
			} else if (figureAktuell == 13 && gewuerfelt == 11) {
				neuePos = 2;
			} else {
				neuePos = figureAktuell + 6;
			}
			break;

		case GLUECK:
			neuePos = figureAktuell + gewuerfelt;
			break;

		case AUFSCHWUNG:
			if (gewuerfelt == 12) {
				neuePos = 63; 
			}
			break;
		default:
			neuePos = figureAktuell;
			break;
		}

		return neuePos;
	}
}