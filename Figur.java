package de.ostfalia.prog.ws25;

import de.ostfalia.prog.ws25.enums.Farbe;

public class Figur {
	private String id;
	private Farbe farbe;
	private int position;
	private boolean isInParadeise;

	public Figur(Farbe farbe, String bezeichnung) {
		this.id = farbe + "-" + bezeichnung;
		this.farbe = farbe;
		this.position = 0;
		this.isInParadeise = false;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Farbe getFarbe() {
		return farbe;
	}

	public void setFarbe(Farbe farbe) {
		this.farbe = farbe;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public boolean isInParadeise() {
		return isInParadeise;
	}

	public void setInParadeise(boolean isInParadeise) {
		this.isInParadeise = isInParadeise;
	}

}
