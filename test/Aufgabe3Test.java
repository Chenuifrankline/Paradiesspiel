package de.ostfalia.prog.ws25.test;

import org.junit.Test;

import de.ostfalia.junit.annotations.AfterMethod;
import de.ostfalia.junit.annotations.TestDescription;
import de.ostfalia.prog.ws25.enums.Farbe;
import de.ostfalia.prog.ws25.interfaces.IParadiesspiel;

/**
 * Testfaelle fuer Aufgabe 3
 * 
 * @author M. Gruendel
 * @author D. Dick
 * @since WS 2025/2026
 *
 */
public class Aufgabe3Test extends Aufgabe2Test {
	
	/*
	 * ***************************************************************************
	 * Testfaelle fuer "Glueck"-Feld
	 * ***************************************************************************
	 */

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Die Figuren landen jeweils 1x auf einem "Glueck"-Feld 
	 * und duerfen sich noch einmal bewegen.
	 */
	@Test
	@AfterMethod("testBewegeFigurNachEnde")
	@TestDescription("Figuren landen auf dem Gluecks-Feld und duerfen sich nochmal bewegen.")
	public void testGlueck1x() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 28}, {16, 39}};
		String konfig  = "GELB-A:12, GELB-B:15, BLAU-B:28";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Figuren GELB-A und GELB-B landen auf einem Gluecks-Feld.");
		move(spiel, Farbe.GELB, "GELB-A", 1, 1, true);
		move(spiel, Farbe.GELB, "GELB-B", 6, 6, true);
		
		evalPosition("Figuren GELB muessen sich vom Glueckfeld weiter bewegen.",
			     spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Eine Figur bewegt sich und, weil sie auf ein "Glueck"-Feld
	 * landet, bewegt sie sich erneut. Dabei landet sie erneut auf ein "Glueck"-Feld
	 * und bewegen sich erneut bis die Kettenreaktion vollzogen ist.
	 */
	@Test
	@AfterMethod("testGlueck1x")
	@TestDescription("Figur landet mehrfach auf einem Gluecks-Feld und darf sich weiter bewegen.")
	public void testGlueckKettenreaktion1() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 40}, {15, 21}};
		String konfig  = "GELB-A:15, GELB-B:21, BLAU-B:28";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Figur BLAU-B landen mehrfach auf einem Gluecks-Feld.\n"
					 + "Kettenreaktion: 28 -> 32 -> 40");
		move(spiel, Farbe.BLAU, "BLAU-B", 2, 2, true);	
		
		evalPosition("Spielerfigur BLAU-B muss jetzt auf Feld 40 stehen.",
			     spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Eine Figur bewegt sich und, weil sie auf ein "Glueck"-Feld
	 * landet, bewegt sie sich erneut. Dabei landet sie erneut auf ein "Glueck"-Feld
	 * und bewegen sich erneut bis die Kettenreaktion vollzogen ist.
	 */
	@Test
	@AfterMethod("testGlueckKettenreaktion1")
	@TestDescription("Figur landet mehrfach auf einem Gluecks-Feld und darf sich weiter bewegen.")
	public void testGlueckKettenreaktion2() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 28}, {22, 21}};
		String konfig  = "GELB-A:10, GELB-B:21, BLAU-B:28";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Figur GELB-A landen mehrfach auf einem Gluecks-Feld.\n"
				     + "Kettenreaktion: 10 -> 14 -> 18 -> 22");
		move(spiel, Farbe.GELB, "GELB-A", 2, 2, true);

		evalPosition("Spielerfigur GELB-A muss jetzt auf Feld 22 stehen.",
			     spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

	/*
	 * ***************************************************************************
	 * Testfaelle fuer das "Bruecke"-Feld
	 * ***************************************************************************
	 */

	/**
	 * 2 Spieler, dessen Figuren sich auf dem Startfeld befinden. Eine
	 * Figur wird bewegt und landet dabei auf ein "Bruecke"-Feld und wird - obwohl es
	 * ihre Ziel war - weiterbefoerdert.
	 */
	@Test
	@AfterMethod("testGlueckKettenreaktion2")
	@TestDescription("Figur landet auf einem Bruecken-Feld und darf sich weiter bewegen.")	
	public void testBrueckeZiel() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB, Farbe.GRUEN};
		int[][] exp    = {{0, 0}, {0, 0}, {12, 0}};
		
		IParadiesspiel spiel = neuesSpiel(farben);
		
		trace.announce("Figur GRUEN-A landen dem Bruecken-Feld.\n"
			     	 + "Bewegung: 0 -> 6 --> 12");
		move(spiel, Farbe.GRUEN, "GRUEN-A", 3, 3, true);
		
		evalPosition("Spielerfigur GRUEN-A muss jetzt auf Feld 12 stehen.",
			     spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);		
	}

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Figuren werden bewegt und kommt an einem "Bruecke"-Feld
	 * vorbei. Die Weiterbewegung findet dann vom Ziel der Bruecke normal weiter
	 * statt.
	 */
	@Test
	@AfterMethod("testBrueckeZiel")
	@TestDescription("Figur ueberschreitet ein Bruecken-Feld und darf sich weiter bewegen.")
	public void testBrueckeUeberschreiten() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 7}, {13, 21}};
		String konfig  = "GELB-A:4, GELB-B:4, BLAU-B:7";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Figur GELB-A und GELB-B ueberschreiten das Bruecken-Feld.\n"
		     	 	 + "GELB-A: 4 -> 5 -> 6 --> 12 -> 13\n"
		     	 	 + "GELB-B: 4 -> 5 -> 6 --> 12 -> 13 -> 14 -> ... -> 21");
		move(spiel, Farbe.GELB, "GELB-A", 1, 2, true);
		move(spiel, Farbe.GELB, "GELB-B", 6, 5, true);
		
		evalPosition("Spielerfigur GELB-A muss auf Feld 13, GELB-B muss auf Feld 21 stehen.",
			     spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);	
	}

	/**
	 * 2 Spieler, dessen Figuren sich auf dem Startfeld befinden. Eine
	 * Figur wird bewegt, kommt an einem "Bruecke"-Feld vorbei und landet schliesslich
	 * auf ein "Glueck"-Feld.
	 */
	@Test
	@AfterMethod("testBrueckeUeberschreiten")
	@TestDescription("Figur ueberschreitet ein Bruecken-Feld und kommt danach auf ein Gluecks-Feld.")	
	public void testBrueckeMitGlueck() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 0}, {0, 22}};	
		
		IParadiesspiel spiel = neuesSpiel(farben);
		
		trace.announce("Figur GELB-B ueberschreiten das Bruecken-Feld und kommt auf ein Gluecks-Feld.\n"
	     	 	 	 + "GELB-B: 0 -> 1 -> ... -> 6 --> 12 -> 13 -> 14 -> 15 -> ... -> 22");
		move(spiel, Farbe.GELB, "GELB-B", 6, 2, true);
		
		evalPosition("Spielerfigur GELB-B muss auf Feld 22 befinden.", spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

	/*
	 * ***************************************************************************
	 * Testfaelle fuer "Aufschwung"-Feld
	 * ***************************************************************************
	 */

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Eine Figur wird bewegt und geht dabei auf ein
	 * "Aufschwung"-Feld vorbei. Es wird keine besondere Reaktion erwartet.
	 */
	@Test
	@AfterMethod("testBrueckeMitGlueck")
	@TestDescription("Figur ueberschreitet ein Aufschwung-Feld.")	
	public void testAufschwungVorbei() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 46}, {53, 46}};	
		String konfig  = "GELB-A:51, GELB-B:46, BLAU-B:46";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Figur GELB-A ueberschreiten ein Aufschwung-Feld ohne besondere Reaktion.");
		move(spiel, Farbe.GELB, "GELB-A", 1, 1, true);
		
		evalPosition("Spielerfigur GELB-A muss sich auf Feld 53 befinden.", spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);		
	}

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem Spielfeld befinden. 
	 * Eine Figur wird bewegt und landet dabei auf ein "Aufschwung"-Feld. Da sie mit 2 6-er 
	 * das Feld erreichte, wird sie direkt zum Paradies befoerdert.
	 */
	@Test	
	@AfterMethod("testAufschwungVorbei")
	@TestDescription("Figur vom Aufschwung-Feld direkt ins Paradies.")
	public void testAufschwungMit12InsParadies() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 46}, {51, 63}};	
		String konfig  = "GELB-A:51, GELB-B:40, BLAU-B:46";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Die Figur GELB-B muss ins Paradies gezogen werden koennen.\n"
					 + "GELB-B: 40 -> 41 -> ... -> 52 --> 63.");
		move(spiel, Farbe.GELB, "GELB-B", 6, 6, true);
		
		evalPosition("Spielerfigur GELB-B muss sich im Paradies (Feld 63) befinden.", spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem Spielfeld befinden. 
	 * Eine Figur wird bewegt und landet dabei auf ein "Aufschwung"-Feld. Da sie nicht mit 
	 * zwei 6-er das Feld erreichte, bleibt sie dort stehen.
	 */
	@Test
	@AfterMethod("testAufschwungMit12InsParadies")
	@TestDescription("Vom Aufschwung-Feld ins Paradies nur mir zwei 6-er.")	
	public void testAufschwungMit7NichtInsParadies() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 4}, {51, 52}};	
		String konfig  = "GELB-A:51, GELB-B:45, BLAU-B:4";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Die Figur GELB-B landet auf einem Aufschwung-Feld und bleibt dort.\n"
				 	 + "GELB-B: 45 -> 46 -> ... -> 52.");
		move(spiel, Farbe.GELB, "GELB-B", 1, 6, true);
		
		evalPosition("Spielerfigur GELB-B muss sich auf Feld 52 befinden.", spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem Spielfeld befinden. 
	 * Eine Figur wird bewegt und kommt bis zum Paradies, muss aber zurueckgehen. Dabei landet sie auf ein
	 * "Aufschwung"-Feld und wird direkt zum Paradies befoerdert, da sie mit zwei 6-er das Feld erreichte.
	 */
	@Test
	@AfterMethod("testAufschwungMit7NichtInsParadies")
	@TestDescription("Vom Paradies zum Aufschwung-Feld wieder ins Paradies.")	
	public void testAufschwungVon62InsParadies() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{0, 46}, {51, 63}};	
		String konfig  = "GELB-A:51, GELB-B:62, BLAU-B:46";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("GELB-B kommt bis zum Paradies, muss aber zurueckgehen. Die Figur landet\n"
					 + "auf einen Aufschwung-Feld und kommt direkt ins Paradies.\n"
			 	 + "GELB-B: 62 -> 63 -> 62 -> ... -> 52 --> 63.");
		move(spiel, Farbe.GELB, "GELB-B", 6, 6, true);
		
		evalPosition("Spielerfigur GELB-B muss sich im Paradies (Feld 63) befinden.", spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

}
