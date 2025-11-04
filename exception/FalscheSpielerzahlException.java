package de.ostfalia.prog.ws25.exception;

public class FalscheSpielerzahlException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	 public FalscheSpielerzahlException() {
	        super("Die Anzahl der Spieler muss zwischen 2 und 6 liegen.");
	    }
	    
	    public FalscheSpielerzahlException(String message) {
	        super(message);
	    }
	    
	    public FalscheSpielerzahlException(int anzahl) {
	        super("Ungültige Spieleranzahl: " + anzahl + ". Die Anzahl muss zwischen 2 und 6 liegen.");
	    }
	}