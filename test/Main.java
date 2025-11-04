package de.ostfalia.prog.ws25.test;

import de.ostfalia.prog.ws25.Figur;
import de.ostfalia.prog.ws25.Paradiesspiel;
import de.ostfalia.prog.ws25.enums.Farbe;
import de.ostfalia.prog.ws25.exception.FalscheSpielerzahlException;

public class Main {

	    public static void main(String[] args) {
	        try {
	            // Spiel mit initialen Figurenpositionen wie im Test
	            Paradiesspiel spiel = new Paradiesspiel(
	             
	                Farbe.BLAU, Farbe.GELB
	            );

	            System.out.println("=== Anfangspositionen ===");
	            for (Figur f : spiel.getFiguren()) {
	                System.out.println(f.getId() + " -> " + f.getPosition());
	            }

	            // Bewegung BLAU-A: 2 und 1
	            spiel.setFarbeAmZug(Farbe.BLAU);
	            boolean bewegtBlauA = spiel.bewegeFigur("BLAU-A", 2, 1);
	            System.out.println("\nBLAU-A bewegt? " + bewegtBlauA);
	            System.out.println("Neue Position BLAU-A: " + spiel.getFigurposition("BLAU-A"));

	            // Bewegung GELB-B: 6 und 6
	            spiel.setFarbeAmZug(Farbe.GELB);
	            boolean bewegtGelbB = spiel.bewegeFigur("GELB-B", 6, 6);
	            System.out.println("\nGELB-B bewegt? " + bewegtGelbB);
	            System.out.println("Neue Position GELB-B: " + spiel.getFigurposition("GELB-B"));

	            System.out.println("\n=== Endpositionen ===");
	            for (Figur f : spiel.getFiguren()) {
	                System.out.println(f.getId() + " -> " + f.getPosition());
	            }

	        } catch (FalscheSpielerzahlException e) {
	            System.err.println("Fehler beim Initialisieren des Spiels: " + e.getMessage());
	        }
	    }
	}
