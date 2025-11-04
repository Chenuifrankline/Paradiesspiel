package de.ostfalia.prog.ws25;

import java.util.ArrayList;
import java.util.List;

import de.ostfalia.prog.ws25.enums.Farbe;
import de.ostfalia.prog.ws25.exception.FalscheSpielerzahlException;

public class Spieler {

	public Farbe farbe;
	public List<Figur> figur;
	public int gewufZahl;
	

	public int getGewufZahl() {
		return gewufZahl;
	}
	public void setGewufZahl(int gewufZahl) {
		this.gewufZahl = gewufZahl;
	}
	public Spieler(Farbe farbe, int anzahlSpielerFIG) throws FalscheSpielerzahlException {

		
		this.farbe = farbe;
		this.figur = new ArrayList<>();

		char figurBezeichnung =  ('A');

		for (int i = 0; i < anzahlSpielerFIG; i++) {
			figur.add(new Figur(farbe, String.valueOf(figurBezeichnung)));
			figurBezeichnung++;
		}
	}
	  public Spieler(Farbe farbe, List<Figur> figuren) {
	        this.farbe = farbe;
	        // store the list reference (or a copy if you prefer)
	        this.figur = figuren;
	    }

	public Farbe getFarbe() {
		return farbe;
	}

	public void setFarbe(Farbe farbe) {
		this.farbe = farbe;
	}

	public List<Figur> getFigur() {
		return figur;
	}

	public void setFigur(List<Figur> figur) {
		this.figur = figur;
	}

	public boolean hatGewonnen() {
		for (int i = 0; i < figur.size(); i++) {
			if (figur.get(i).isInParadeise() == true) {
				return true;
			}
		}
		return false;

	}
}
