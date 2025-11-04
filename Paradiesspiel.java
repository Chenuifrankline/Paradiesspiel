package de.ostfalia.prog.ws25;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import de.ostfalia.prog.ws25.enums.Farbe;
import de.ostfalia.prog.ws25.exception.FalscheSpielerzahlException;
import de.ostfalia.prog.ws25.interfaces.IParadiesspiel;

public class Paradiesspiel implements IParadiesspiel {

	private List<Spieler> spielerList = new ArrayList<>();
	private List<Figur> figuren = new ArrayList<>();
	private Spielbrett brett;
	;
	private int aktuellerSpielerIndex = 0;
	private Farbe gewinner = null;
	private Farbe farbeAmzug = null;
	public int a = 0;

	// Standard-Konstruktor: Spieler anhand der Farben erzeugen
	public Paradiesspiel(Farbe... farben) throws FalscheSpielerzahlException {
		figuren = new ArrayList<>();
		spielerList = new ArrayList<>();

		for (int i = 0; i < farben.length; i++) {
			Spieler s = new Spieler(farben[i], 2);
			spielerList.add(s);
			figuren.addAll(s.getFigur());
		}
		brett = new Spielbrett(figuren);
		

	}

	// Konstruktor mit Konfiguration
	public Paradiesspiel(String conf, Farbe... farben) throws FalscheSpielerzahlException {
		figuren = new ArrayList<>();
		spielerList = new ArrayList<>();

		// Create players for specified colors
		for (Farbe f : farben) {
			Spieler s = new Spieler(f, 2);
			spielerList.add(s);
			figuren.addAll(s.getFigur());
		}
		brett = new Spielbrett(figuren);

		// set figure positions
		parseAndSetConfiguration(conf, farben);
	}

	private void parseAndSetConfiguration(String conf, Farbe[] validFarben) {
		Map<String, Integer> config = new HashMap<>();
		String[] parts = conf.split(",");

		for (String part : parts) {
			String[] keyValue = part.trim().split(":");
			if (keyValue.length == 2) {
				String figureId = keyValue[0].trim();
				int position = Integer.parseInt(keyValue[1].trim());
				config.put(figureId, position);
			}
		}

		// Set positions for figures that match valid players
		for (Figur f : figuren) {
			if (config.containsKey(f.getId())) {
				int pos = config.get(f.getId());
				f.setPosition(pos);
				if (pos == 63) {
					f.setInParadeise(true);
				}
			}
		}
	}

	@Override
	public Farbe getFarbeAmZug() {
		if (spielerList.isEmpty()) {
			return null;
		}
		return spielerList.get(aktuellerSpielerIndex).getFarbe();
	}

	@Override
	public void setFarbeAmZug(Farbe farbe) {
		for (int i = 0; i < spielerList.size(); i++) {
			if (spielerList.get(i).getFarbe() == farbe) {
				aktuellerSpielerIndex = i;
				return;
			}
		}
	}

	@Override
	public int getFigurposition(String figur) {
		for (int i = 0; i < figuren.size(); i++) {
			if (figuren.get(i).getId().equals(figur)) {
				return figuren.get(i).getPosition();
			}
		}
		return -1;
	}

	@Override
	public boolean bewegeFigur(String figur, int... augenzahlen) {
		// Game is over Wenn das Spiel schon einen Gewinner hat, kann keine Figur mehr
		if (gewinner != null) {
			return false;
		}

		// Figur anhand der ID suchen
		// Figur existiert nicht oder schon im Paradies
		int index = -1;
		for (int i = 0; i < figuren.size(); i++) {
			if (figuren.get(i).getId().equals(figur)) {
				index = i;
				break;
			}
		}
		if (index == -1)
			return false;

		Figur f = figuren.get(index);
		// Figure in paradise cannot move
		if (f.isInParadeise())
			return false;

		// Check if figure belongs to current player
		Spieler aktuellerSpieler = spielerList.get(aktuellerSpielerIndex);
		if (!aktuellerSpieler.getFigur().contains(f)) {
			return false;
		}

		int summe = 0;
		for (int w : augenzahlen)
			summe += w;

		int neuePos = brett.berechneNeuePosition(f.getPosition(), summe);

		// Paradiesregel:
		if (neuePos > 63) {
			int ueber = neuePos - 63; //
			neuePos = 63 - ueber; //
		}

		f.setPosition(neuePos);

		// Check if figure reached paradise
		if (neuePos == 63) {
			f.setInParadeise(true);
		}

		// Check if current player has won
		if (aktuellerSpieler.hatGewonnen()) {
			gewinner = aktuellerSpieler.getFarbe();
		}

		// Next player
		aktuellerSpielerIndex = (aktuellerSpielerIndex + 1) % spielerList.size();

		return true;
	}

	@Override
	public Farbe getGewinner() {
		return gewinner;
	}

	public List<Figur> getFiguren() {
		return figuren;
	}

	@Override
	public Farbe[] getAlleSpieler() {
		Farbe[] farbArray = new Farbe[spielerList.size()];
		for (int i = 0; i < spielerList.size(); i++) {
			farbArray[i] = spielerList.get(i).getFarbe();
		}
		return farbArray;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Paradiesspiel:\n");
		for (Figur f : figuren) {
			sb.append(f.getId()).append(" -> ").append(f.getPosition()).append("\n");
		}
		return sb.toString();
	}
}
