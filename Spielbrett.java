package de.ostfalia.prog.ws25;

import java.util.ArrayList;
import java.util.List;
import de.ostfalia.prog.ws25.enums.EreignisTyp;

public class Spielbrett {
	private List<Feld> felder;
	private List<Figur> figur;


	public Spielbrett(List<Figur> figur) {
		this.felder = new ArrayList<>();
		this.figur = figur;
		initialisiereFelde();
	}

	public List<Feld> initialisiereFelde() {
		for (int i = 0; i < 64; i++) {
			Feld feld;
			switch (i) {
			case 0:
				feld = new StandardFelde(i,figur);
				break;
			case 5, 9:
				feld = new Ereignisfeld(i, EreignisTyp.PECH,figur);
				break;
			case 6:
				feld = new Ereignisfeld(i, EreignisTyp.BRUECKE,figur);
				break;
			case 14, 18, 27, 32, 36, 50:
				feld = new Ereignisfeld(i, EreignisTyp.GLUECK,figur);
				break;
			case 19:
				feld = new Ereignisfeld(i, EreignisTyp.LABYRINTH,figur);
				break;
			case 24, 41, 54:
				feld = new Ereignisfeld(i, EreignisTyp.DESASTER,figur);
				break;
			case 52:
				feld = new Ereignisfeld(i, EreignisTyp.AUFSCHWUNG,figur);
				break;
			case 58:
				feld = new Ereignisfeld(i, EreignisTyp.NEUANFANG,figur);
				break;
			case 63:
				feld = new ParadiseFeld(i,figur);
				break;
			default:
				feld = new StandardFelde(i,figur);
			}
			felder.add(feld);
		}
		return felder;
	}

	public int berechneNeuePosition(int startPo, int summeAugen) {
	 int startPos = startPo;
		int verbleibendeSchritte = summeAugen;

		// Step-by-step movement
		while (verbleibendeSchritte != 0) {
			if (verbleibendeSchritte > 0) {
				startPos++;
				verbleibendeSchritte--;
			} 

			// Bridge jump when crossing field 6
			if (startPos == 6 && summeAugen > 0) {
				startPos = 12;
			}
		}

		// Paradise bounce
		if (startPos > 63) {
			int ueber = startPos - 63;
			startPos = 63 - ueber;
		}

		if (startPos < 0)
			startPos = 0;

		return verarbeiteEreignisfeld(startPos, summeAugen);
	}

	private int verarbeiteEreignisfeld(int position, int originalWurf) {
		// Don't process paradise or positions out of bounds
		if (position == 63 || position < 0 || position >= felder.size()) {
			return position;
		}
		Feld feld = felder.get(position);
		if (feld instanceof Ereignisfeld) {

			Ereignisfeld ereignis = (Ereignisfeld) feld;
			int neuePos = ereignis.positionimBrett(originalWurf, position);
			if (neuePos != position && neuePos != 63) {
				return verarbeiteEreignisfeld(neuePos, originalWurf);
			}
			return neuePos;
		}

		return position;
	}

	public List<Feld> getFelder() {
		return felder;
	}

	public List<Feld> getFeld() {
		return felder;
	}

	public void setFeld(List<Feld> feld) {
		this.felder = feld;
	}

	public List<Figur> getFigur() {
		return figur;
	}

	public void setFigur(List<Figur> figur) {
		this.figur = figur;
	}

}