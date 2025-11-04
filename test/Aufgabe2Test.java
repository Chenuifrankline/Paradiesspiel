package de.ostfalia.prog.ws25.test;

import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.DisableOnDebug;
import org.junit.rules.RuleChain;
import org.junit.rules.TestRule;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;

import de.ostfalia.junit.annotations.AfterMethod;
import de.ostfalia.junit.annotations.TestDescription;
import de.ostfalia.junit.base.IMessengerRules;
import de.ostfalia.junit.base.ITraceRules;
import de.ostfalia.junit.common.Format;
import de.ostfalia.junit.common.Version;
import de.ostfalia.junit.conditional.PassTrace;
import de.ostfalia.junit.execution.TestCondition;
import de.ostfalia.junit.rules.MessengerRule;
import de.ostfalia.junit.rules.RuleControl;
import de.ostfalia.junit.rules.TraceRule;
import de.ostfalia.junit.runner.TopologicalSortRunner;
import de.ostfalia.prog.ws25.Paradiesspiel;
import de.ostfalia.prog.ws25.enums.Farbe;
import de.ostfalia.prog.ws25.exception.FalscheSpielerzahlException;
import de.ostfalia.prog.ws25.interfaces.IParadiesspiel;

/**
 * Testfaelle fuer Aufgabe 2
 * 
 * @author M. Gruendel
 * @author D. Dick
 * @since WS 2025/2026
 *
 */
@RunWith(TopologicalSortRunner.class)
public class Aufgabe2Test {
	
	protected RuleControl opt = RuleControl.NONE;
	protected IMessengerRules messenger = MessengerRule.newInstance(opt); 	
	protected ITraceRules trace = TraceRule.newInstance(opt);
	
	protected String msgContr  = "Konstruktoraufruf Paradiesspiel(%s) fuer Instanz %s.";
	protected String msgContr2 = "Konstruktoraufruf Paradiesspiel(\"%s\", %s) fuer Instanz %s.";
	protected String msgCall   = "Aufruf der Methode %s().";
	protected String msgPos    = "Aufruf der Methode getFigurposition(\"%s\") muss %d liefern.";
	protected String msgImpl   = "Fehler in der Implementierung.";
	protected String msgError  = "%s nicht korrekt implementiert.";
	  
	@Rule
	public TestRule chain = RuleChain
		.outerRule(trace)
		.around(messenger);
	
	@Rule
    public TestRule timeout = new DisableOnDebug(
                              new Timeout(1000, TimeUnit.MILLISECONDS));

	@BeforeClass
	public static void beforeAll() throws IOException {
		assertTrue(Version.INCOMPATIBLE, Version.request("4.6.8"));
		PassTrace.preProcessorDefaults();
		TestCondition.clear();
	}
	
	@AfterClass
	public static void afterAll() throws IOException {}
	
	/**
	 * Test erzeugt zwei Instanzen der Klasse Paradiesspiel.
	 * Instanzen des Spiels muessen unabhaengig voneiander arbeiten.	
	 * @throws FalscheSpielerzahlException 
	 */
	@Test
	@TestDescription("Zwei Instanzen des Spiels muessen unabhaengig voneiander arbeiten.")
	public void testZweiInstanzen() throws Exception {
		Farbe[] farbenA = { Farbe.BLAU, Farbe.GELB, Farbe.GRUEN, Farbe.ROT };
		Farbe[] farbenB = { Farbe.ROT, Farbe.SCHWARZ };
		
		trace.add(msgContr, farbenA, "spielA");
		IParadiesspiel spielA = new Paradiesspiel(farbenA);
		trace.add(msgContr, farbenB, "spielB");
		IParadiesspiel spielB = new Paradiesspiel(farbenB);
		
		trace.announce("Instanz spielA muss die Farben %s besitzen.\n"
					 + "Instanz spielB muss die Farben %s besitzen.", 
					 (Object)farbenA, (Object)farbenB);
		
		trace.add(PassTrace.ifEquals(msgCall, farbenA, spielA.getAlleSpieler(), 
				"spielA.getAlleSpieler"));
		trace.add(PassTrace.ifEquals(msgCall, farbenB, spielB.getAlleSpieler(), 
				"spielB.getAlleSpieler"));
		
		trace.terminateOnOccurrences(msgError, "getAlleSpieler()");		
	}	
	
	/**
	 * Test erzeugt 3 Spieler, dessen Figuren sich auf dem 
	 * Startfeld befinden muessen.
	 */
	@Test	
	@AfterMethod("testZweiInstanzen")
	@TestDescription("Alle Figuren von 3 Spielern auf den Startfeld.")
	public void test3SpielerStartfeld() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB, Farbe.WEISS};
		
		neuesSpiel(farben);
		
		trace.terminateOnOccurrences(msgImpl);
	}	
	
	/**
	 * Test erzeugt 6 Spieler, dessen Figuren sich auf dem 
	 * Startfeld befinden muessen.
	 * 
	 */
	@Test	
	@AfterMethod("test3SpielerStartfeld")
	@TestDescription("Alle Figuren von 6 Spielern auf den Startfeld.")
	public void test6SpielerStartfeld() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB, Farbe.GRUEN, Farbe.ROT, Farbe.SCHWARZ, Farbe.WEISS};
		
		neuesSpiel(farben);

		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * Test erzeugt 3 Spieler, dessen Figuren sich auf dem Startfeld befinden
	 * muessen. Es wird im Test nach einer Figur gesucht, die nicht existiert (Farbe
	 * nicht vorhanden).
	 */
	@Test
	@AfterMethod("test6SpielerStartfeld")
	@TestDescription("Nicht vorhandene Figuren haben die Position -1.")	
	public void testErrorFarbe() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		
		Farbe[] unknown  = {Farbe.ROT};
		int[][] notExist = {{-1, -1}};
		
		IParadiesspiel spiel = neuesSpiel(farben);
		
		evalPosition("Die Figuren des Spielers ROT druefen sich nicht auf dem Spielfeld befinden.",
			     spiel, unknown, notExist);

		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * Test erzeugt 2 Spieler, dessen Figuren sich auf dem Startfeld befinden
	 * muessen. Es wird im Test nach einer Figur gesucht, die nicht existiert (Name
	 * nicht korrekt).
	 */
	@Test
	@AfterMethod("testErrorFarbe")
	@TestDescription("Nicht vorhandene Figuren haben die Position -1.")	
	public void testErrorName() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		
		IParadiesspiel spiel = neuesSpiel(farben);
				
		String figur = "BLAU-X";				
		trace.announce("Die Figur BLAU-X existiert nicht und darf daher nicht gefunden werden.");
		trace.add(PassTrace.ifEquals(msgPos, -1, spiel.getFigurposition(figur), figur, -1));		
		
		trace.terminateOnOccurrences(msgImpl);		
	}
	
	/**
	 * Test erzeugt 2 Spieler, dessen Figuren sich nicht auf dem Startfeld,
	 * sondern auf anderen Positionen auf dem Spielfeld befinden.
	 */
	@Test
	@AfterMethod("testErrorName")
	@TestDescription("Vordefinierte Positionen der Spielerfiguren.")	
	public void testStartpositionKonfiguriert() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		String konfig  = "GELB-A:30, GELB-B:37, BLAU-B:7";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		Farbe[] farben2 = {Farbe.GRUEN, Farbe.ROT, Farbe.SCHWARZ, Farbe.WEISS};
		int[][] exp2    = {{-1, -1}, {-1, -1}, {-1, -1}, {-1, -1}};
		evalPosition("Alle nicht teilnehmenden Figuren haben Position -1.",
			     spiel, farben2, exp2);
		
		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * Test erzeugt 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Der Konfigurations-String fuer den Konstruktor enthaelt eine
	 * zusaetzliche Farbe, deren Figuren sich aber nicht auf dem Spielfeld befinden duerfen.
	 */
	@Test
	@AfterMethod("testStartpositionKonfiguriert")
	@TestDescription("Konfiguration enthaelt eine Farbe, die nicht am Spiel teilnimmt.")	
	public void testFehlerKonfiguation() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		String konfig  = "GELB-A:30, BLAU-B:7, GRUEN-A:3";
		
		trace.add(msgContr2, konfig, farben, "spiel");
		IParadiesspiel spiel = new Paradiesspiel(konfig, farben);
				
		Farbe[] farben2 = {Farbe.BLAU, Farbe.GELB, Farbe.GRUEN};
		int[][] pos     = {{0, 7}, {30, 0}, {-1, -1}};
		evalPosition("Erwartete Positionen der Spielerfiguren BLAU [0, 7] und GELB [30, 0].\n"
				   + "Spielerfiguren GRUEN duerfen sich nicht auf dem Spielfeld befinden.",
			          spiel, farben2, pos);
		
		trace.terminateOnOccurrences(msgImpl);
	}
	
	/*
	 * ***************************************************************************
	 * Testfaelle fuer die Bewegung der Figur
	 * ***************************************************************************
	 */
	
	/**
	 * Test erzeugt 3 Spieler, dessen Figuren sich auf dem Startfeld befinden und
	 * von dort aus bewegt werden. Alle gewuenschte Figuren exisitieren und koennen
	 * bewegt werden.
	 */
	@Test
	@AfterMethod("testFehlerKonfiguation")
	@TestDescription("Bewegen der Spielerfiguren aus der Startposition.")
	public void testBewegeFigur() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB, Farbe.GRUEN};
		int[][] exp    = {{4, 0}, {0, 0}, {4, 3}};
		
		IParadiesspiel spiel = neuesSpiel(farben);

		trace.announce("Setzen der Farbe Am Zug und bewegen der Figuren.");
		move(spiel, Farbe.GRUEN, "GRUEN-A", 2, 2, true);
		move(spiel, Farbe.BLAU, "BLAU-A", 1, 3, true);
		move(spiel, Farbe.GRUEN, "GRUEN-B", 1, 2, true);
		
		evalPosition("Spielerfiguren muessen sich auf neuer Position befinden.",
			     spiel, farben, exp);
		
		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * 2 Spieler, dessen Figuren sich auf dem Startfeld befinden. Die
	 * gewuenschte Figur exisitiert nicht (Name nicht vorhanden) und kann daher nicht
	 * bewegt werden.
	 */
	@Test
	@AfterMethod("testBewegeFigur")
	@TestDescription("Bewegen einer unbekannten Figur.")	
	public void testBewegeFigurNameUnbekannt() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GRUEN};
		int[][] exp    = {{0, 0}, {0, 0}};
		
		IParadiesspiel spiel = neuesSpiel(farben);
		
		trace.announce("Die Figur GRUEN-X existiert nicht und kann nicht bewegt werden.");
		move(spiel, Farbe.GRUEN, "GRUEN-X", 1, 4, false);

		evalPosition("Position der Spielerfiguren darf sich nicht veraendert haben.",
			     spiel, farben, exp);
		
		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * 2 Spieler, dessen Figuren sich auf dem Startfeld befinden. Die gewaehlte Figur 
	 * gehoert aber nicht zum Spieler, der den Zug hat, und kann daher nicht
	 * bewegt werden.
	 */
	@Test
	@AfterMethod("testBewegeFigurNameUnbekannt")
	@TestDescription("Bewegen einer Figur dessen Farbe nicht am Zug ist.")
	public void testBewegeFigurNichtVomSpieler() throws Exception {
		Farbe[] farben = {Farbe.GELB, Farbe.GRUEN};
		int[][] exp    = {{0, 0}, {0, 0}};
		
		IParadiesspiel spiel = neuesSpiel(farben);
		
		trace.announce("Die Figur GRUEN-A gehoert nicht zum Spieler GELB und\n"
					 + "kann nicht bewegt werden.");
		move(spiel, Farbe.GELB, "GRUEN-A", 1, 4, false);

		evalPosition("Position der Spielerfiguren darf sich nicht veraendert haben.",
			     spiel, farben, exp);

		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * 2 Spieler, dessen Figuren sich auf dem Startfeld befinden. Die gewuenschte 
	 * Figur exisitiert nicht (Farbe nicht bekannt) und kann daher nicht
	 * bewegt werden.
	 */
	@Test
	@AfterMethod("testBewegeFigurNichtVomSpieler")
	@TestDescription("Bewegen einer Figur die nicht existiert.")
	public void testBewegeFigurUnbekannteFarbe() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GRUEN};
		int[][] start  = {{0, 0}, {0, 0}};
		
		IParadiesspiel spiel = neuesSpiel(farben);
		
		trace.announce("Die Figur WEISS-A existiert nicht und kann nicht bewegt werden.");
		move(spiel, Farbe.GRUEN, "WEISS-A", 3, 4, false);

		evalPosition("Position der Spielerfiguren darf sich nicht veraendert haben.",
			     spiel, farben, start);

		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * Test erzeugt 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Alle Figuren, die bewegt werden sollten, koennen das
	 * Paradiesfeld erreichen und auch dort beleiben.
	 */
	@Test
	@AfterMethod("testBewegeFigurUnbekannteFarbe")
	@TestDescription("Bewegen von Figuren ins Paradiesfeld erfolgreich.")
	public void testBewegeFigurParadiesBleiben() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{63, 51}, {0, 63}};
		String konfig  = "BLAU-A:60, BLAU-B:51, GELB-B:51";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);

		trace.announce("Figur BLAU-A und GELB-B ins Paradiesfeld ziehen.");
		move(spiel, Farbe.BLAU, "BLAU-A", 2, 1, true);
		move(spiel, Farbe.GELB, "GELB-B", 6, 6, true);
		
		evalPosition("Figur BLAU-A und GELB-B muessen sich im Paradiesfeld befinden.",
			     spiel, farben, exp);		
		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Alle Figuren, die bewegt werden sollen, koennen nicht im
	 * Paradiesfeld bleiben und muessen die zuviel gewuerfelte Augenzahlen
	 * zuruecklaufen.
	 */
	@Test
	@AfterMethod("testBewegeFigurParadiesBleiben")
	@TestDescription("Figuren, die das Paradiesfeld betreten, mussen die zuviel gewuerfelte Augenzahlen "
			       + "zuruecklaufen.")
	public void testBewegeFigurParadiesZurueck() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{60, 51}, {0, 61}};
		String konfig  = "BLAU-A:61, BLAU-B:51, GELB-B:62";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("BLAU-A und GELB-B stehen vor dem Paradiesfeld, wuerfeln\n"
					 + "aber eine zu hohe Augenzahl.");
		move(spiel, Farbe.BLAU, "BLAU-A", 2, 3, true);
		move(spiel, Farbe.GELB, "GELB-B", 1, 2, true);
		
		evalPosition("BLAU-A und GELB-B muessen die zuviel gewuerfelte\n"
				   + "Augenzahlen zuruecklaufen.", spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Es wird versucht eine Figur, die sich bereits im Paradies
	 * befindet zu bewegen.
	 */
	@Test
	@AfterMethod("testBewegeFigurParadiesZurueck")
	@TestDescription("Figuren im Paradies koennen sich nicht mehr bewegt werden.")
	public void testBewegeFigurAusDemParadies() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{63, 51}, {0, 63}};
		String konfig  = "BLAU-A:63, BLAU-B:51, GELB-B:63";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Versuch BLAU-A aus dem Paradiesfeld zu ziehen.");
		move(spiel, Farbe.BLAU, "BLAU-A", 1, 5, false);
		
		evalPosition("Die Figur BLAU-A darf das Paradies nicht verlassen.", spiel, farben, exp);
		trace.terminateOnOccurrences(msgImpl);
	}

	/*
	 * ***************************************************************************
	 * Testfaelle fuer Gewinner
	 * ***************************************************************************
	 */
	
	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Zwei Spieler haben je eine Figur im Paradies.
	 * Nachdem eine weitere Figur ins Paradies bewegt wurde, steht der Gewinner
	 * fest.
	 */
	@Test
	@AfterMethod("testBewegeFigurAusDemParadies")
	@TestDescription("Spieler mit zwei Figuren im Paradies ist der Gewinner.")
	public void testGewinner() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{63, 63}, {0, 63}};
		String konfig  = "BLAU-A:63, BLAU-B:61, GELB-B:63";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("BLAU und GELB haben je eine Figur im Paradies.\n"
					 + "Es darf noch keinen Gewinner geben.");
		evalGewinner(spiel, null);
		
		trace.announce("Figur BLAU-B ins Paradiesfeld ziehen.");
		move(spiel, Farbe.BLAU, "BLAU-B", 1, 1, true);
		
		evalPosition("Spieler BLAU hat zwei Figuren im Paradies und ist Gewinner.", 
				     spiel, farben, exp);
		evalGewinner(spiel, Farbe.BLAU);
		trace.terminateOnOccurrences(msgImpl);
	}
	
	/**
	 * 2 Spieler, dessen Figuren sich zum Teil bereits verteilt auf dem
	 * Spielfeld befinden. Ein Spieler zieht eine dritte Figuren ins Paradies 
	 * und ist somit der Gewinner. Keine weitere Figur kann bewegt werden.
	 */
	@Test
	@AfterMethod("testGewinner")
	@TestDescription("Nachdem der Gewinner feststeht, kann keine Figur mehr bewegt werden.")
	public void testBewegeFigurNachEnde() throws Exception {
		Farbe[] farben = {Farbe.BLAU, Farbe.GELB};
		int[][] exp    = {{63, 63}, {0, 63}};
		String konfig  = "BLAU-A:63, BLAU-B:61, GELB-B:63";
		
		IParadiesspiel spiel = neuesSpiel(konfig, farben);
		
		trace.announce("Figur BLAU-B ins Paradiesfeld ziehen.");
		move(spiel, Farbe.BLAU, "BLAU-B", 1, 1, true);		
		evalPosition("Spieler BLAU hat zwei Figuren im Paradies und ist Gewinner.", 
				     spiel, farben, exp);
		evalGewinner(spiel, Farbe.BLAU);
		
		trace.announce("Versuch Figur GELB-A nach dem Spielende zu bewegen.");
		move(spiel, Farbe.GELB, "GELB-A", 1, 1, false);
		evalPosition("Nach dem Spielende darf sich keine Figur mehr bewegen.", 
			         spiel, farben, exp);
		
		trace.terminateOnOccurrences(msgImpl);
	}

	//--------------------------------------------------
	
	protected IParadiesspiel neuesSpiel(Farbe... farben) throws Exception {
		trace.add(msgContr, farben, "spiel");
		IParadiesspiel spiel = new Paradiesspiel(farben);
		int[][] start = new int[farben.length][2];
		String msg = Format.toString("Spielerfiguren %s auf dem Startfeld 0.", (Object)farben);
		evalPosition(msg, spiel, farben, start);
		trace.terminateOnOccurrences("Nicht alle Figuren befinden sich auf dem Startfeld.");
		return spiel;
	}
	
	protected IParadiesspiel neuesSpiel(String konfig, Farbe... farben) throws Exception {
		trace.add(msgContr2, konfig, farben, "spiel");
		IParadiesspiel spiel = new Paradiesspiel(konfig, farben);
		
		Map<String, Integer> map = new LinkedHashMap<>();
		for (Farbe farbe : farben) {
			map.put(farbe.name() + "-A", 0);
			map.put(farbe.name() + "-B", 0);
		}		
		for (String figurPos : konfig.split("\\s*,\\s*")) {
			String[] parts = figurPos.split("\\:");
			if (map.containsKey(parts[0])) {
				map.put(parts[0], Integer.parseInt(parts[1]));
			}
		}
		int idx = 0;
		int[][] start = new int[farben.length][2];
		for (Farbe farbe : farben) {
			start[idx][0] = map.get(farbe.name() + "-A");
			start[idx][1] = map.get(farbe.name() + "-B");
			idx++;
		}
		String msg = Format.toString("Spielerfiguren %s auf dem Spielfeld.", (Object)farben);
		evalPosition(msg, spiel, farben, start);	
		trace.terminateOnOccurrences("Nicht alle Figuren befinden sich auf den konfigurierten Feldern.");
		return spiel;
	}
	

	protected void evalPosition(String message, IParadiesspiel spiel, Farbe[] farben, int[][] pos) {
		trace.announce(message);
		trace.add("Aufruf der Methode getFigurposition(String)");
		int idx = 0;
		ITraceRules subTrace = trace.getDependent();
		for (Farbe farbe : farben) {
			String a = farbe + "-A";
			String b = farbe + "-B";
			subTrace.add(PassTrace.ifEquals(msgPos, pos[idx][0], spiel.getFigurposition(a), a, pos[idx][0]));
			subTrace.add(PassTrace.ifEquals(msgPos, pos[idx][1], spiel.getFigurposition(b), b, pos[idx][1]));
			idx++;
		}
		trace.addDependentTrace(null);
	}
	
	protected void evalPosition(IParadiesspiel spiel, String figur, int pos) {
		trace.add("Figur %s muss sich auf Feld %d befinden.", figur, pos);
		trace.addInfo(PassTrace.ifEquals(msgPos, pos, spiel.getFigurposition(figur), figur, pos));		
	}
	
	protected void evalGewinner(IParadiesspiel spiel, Farbe exp) {
		trace.add("Aufruf der Methode getGewinner() muss %s liefern.", exp);
		trace.addInfo(PassTrace.ifEquals("Gewinner des Spiels", exp, spiel.getGewinner()));		
	}
	
	protected void move(IParadiesspiel spiel, Farbe farbe, String figur, 
			  int az1, int az2, boolean expected) {
		ITraceRules subTrace = trace.getDependent();
		trace.add("Bewegen der Figur %s mit Augenzahl %d und %d.", figur, az1, az2);
		subTrace.add("Aufruf von setFarbeAmZug(%s)", farbe);
		spiel.setFarbeAmZug(farbe);
		
		subTrace.add("Aufruf von bewegeFigur(\"%s\", %d, %d) muss %b liefern.", figur, az1, az2, expected);
		boolean move = spiel.bewegeFigur(figur, az1, az2);
		subTrace.addInfo(PassTrace.ifEquals("Rueckgabe der Methode.", expected, move));
		trace.addDependentTrace(null);
	}

}
