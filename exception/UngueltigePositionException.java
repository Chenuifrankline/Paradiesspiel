package de.ostfalia.prog.ws25.exception;

public class UngueltigePositionException extends RuntimeException {
    
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UngueltigePositionException() {
        super("Figur kann nicht auf diesem Feld positioniert werden.");
    }
    
    public UngueltigePositionException(String message) {
        super(message);
    }
    
    public UngueltigePositionException(int position, String grund) {
        super("Position " + position + " ist ungültig: " + grund);
    }
    
    public UngueltigePositionException(String figurId, int position) {
        super("Figur " + figurId + " kann nicht auf Position " + position + " platziert werden.");
    }
}