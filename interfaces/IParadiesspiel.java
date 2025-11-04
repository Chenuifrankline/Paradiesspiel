package de.ostfalia.prog.ws25.interfaces;

import de.ostfalia.prog.ws25.enums.Farbe;

/**
 * Das Interface gibt Aufschluss über die benötigten Methoden, so dass die
 * automatische Testbarkeit der Implementierung des Spiels gewährleistet wird.
 * Anhand der Beschreibung der Methode kann auch ihre erwartete Funktionalität
 * in Erfahrung gebracht werden.
 * 
 */
public interface IParadiesspiel {

	/**
	 * Dieser Konstruktor initialisiert ein Spiel, indem die als Parameter
	 * mitgegebenen Farben die einzelnen Spieler darstellen. In diesem Fall werden
	 * alle benötigten Figuren auf dem Startfeld positioniert. Es werden im übrigen
	 * nur Spieler bzw. Figuren erzeugt, deren Farbe als Parameter mitgegeben
	 * wurden.
	 * 
	 * Zusammen mit der Farbe kann auch die Information zum Aussetzen mitgegeben
	 * werden (relevant ab Aufgabe 4).
	 * 
	 * @param farben Die Farben, die die Spieler tragen werden. Zum Beispiel:
	 * 
	 *               {"BLAU", "GELB", "GRUEN", "ROT", "SCHWARZ", "WEISS"} -> es
	 *               werden 6 Spieler erzeugt, deren Figuren auf dem Startfeld
	 *               positioniert werden. Keiner der Spieler muss aussetzen.
	 * 
	 *               {"BLAU", "GELB"} -> es werden 2 Spieler erzeugt, deren Figuren
	 *               auf dem Startfeld positioniert werden. Keiner der Spieler muss
	 *               aussetzen.
	 * 
	 *               {"BLAU", "GELB:T"} -> es werden 2 Spieler erzeugt, deren
	 *               Figuren auf dem Startfeld positioniert werden. Zusätzlich
	 *               bekommt der Spieler GELB die Information, dass er aussetzen
	 *               muss.
	 */
//	public Paradiesspiel(Farbe... farben);

	/**
	 * Dieser Konstruktor initialisiert ein Spiel, indem die als Parameter
	 * mitgegebenen Farben die einzelnen Spieler darstellen. Es werden im übrigen
	 * nur Spieler bzw. Figuren erzeugt, deren Farbe als Parameter mitgegeben
	 * wurden.
	 * 
	 * Darüber hinaus werden die Figuren, die in dem Konfigurationsstring vorkommen,
	 * so positioniert, wie im String gefordert. Weitere Figuren, die evt. notwendig
	 * sind, aber im String nicht vorkommen, werden erwartungsgemäß auf dem Startfeld
	 * positioniert.
	 * 
	 * @param conf   ein String mit den Namen und Positionen der einzelnen Figuren,
	 *               die zwar im Spiel vorhanden sind, aber nicht auf dem Startfeld
	 *               positioniert werden (z. B. "GELB-A:30, GELB-B:37, BLAU-B:7"
	 *               oder "GELB-A:19, GELB-B:37, BLAU-B:7")
	 * 
	 * @param farben Die Farben, die die Spieler tragen werden. Zum Beispiel:
	 * 
	 *               {"BLAU", "GELB", "GRUEN", "ROT", "SCHWARZ", "WEISS"} -> es
	 *               werden 6 Spieler erzeugt, deren Figuren auf dem Startfeld
	 *               positioniert werden. Keiner der Spieler muss aussetzen.
	 * 
	 *               {"BLAU", "GELB"} -> es werden 2 Spieler erzeugt, deren Figuren
	 *               auf dem Startfeld positioniert werden. Keiner der Spieler muss
	 *               aussetzen.
	 * 
	 *               {"BLAU", "GELB:T"} -> es werden 2 Spieler erzeugt, deren
	 *               Figuren auf dem Startfeld positioniert werden. Zusätzlich
	 *               bekommt der Spieler GELB die Information, dass er aussetzen
	 *               muss.
	 */
//	public Paradiesspiel(String conf, Farbe... farben);

	/**
	 * Methode liefert die Farbe zurück, die den Spielzug hat.
	 * 
	 * @return Die Farbe, die den Spielzug hat
	 */
	public Farbe getFarbeAmZug();

	/**
	 * Methode gibt per Befehl den Spielzug an eine bestimmte Farbe.
	 * 
	 * @param farbe Die Farbe, die den Spielzug bekommt
	 */
	public void setFarbeAmZug(Farbe farbe);

	/**
	 * Methode liefert die Position (Feldnummer) der gesuchten Figur, sofern sie
	 * existiert.
	 * 
	 * @param figur Der Name der gesuchten Figur (z.B. "BLAU-A")
	 * 
	 * @return Die aktuelle Position bzw. Feldnummer der gesuchten Figur oder -1,
	 *         falls sie nicht existiert
	 */
	public int getFigurposition(String figur);

	/**
	 * Methode bewegt die angegebene Figur auf eine neue Position. Die Anzahl Felder,
	 * um die sich die Figur bewegen soll, ergibt sich aus der Summe der Augenzahlen.
	 * 
	 * @param figur
	 *            Der Name der Figur, welche bewegt werden soll (z.B. "BLAU-A")
	 * @param augenzahlen
	 *            Eine (oder mehrere) zufällig gewürfelte Zahl(en)
	 * 
	 * @return true, wenn die Figur bewegt werden konnte bzw. durfte; ansonsten
	 *         false. Methode liefert auch false, falls die gewünschte Figur nicht
	 *         gefunden werden konnte.
	 */
	public boolean bewegeFigur(String figur, int... augenzahlen);

	/**
	 * Methode liefert die Farbe des Gewinners.
	 * 
	 * @return die Farbe des Gewinners oder null, wenn es noch keinen Gewinner gibt.
	 */
	public Farbe getGewinner();

	/**
	 * Methode liefert ein Array mit den Farben der aktiven Spieler.
	 * 
	 * @return ein Array mit den Farben der Spieler.
	 */
	public Farbe[] getAlleSpieler();

	/**
	 * Methode formt das Spiel so um, dass es auf einer Textkonsole auf eine
	 * sinnvolle Art und Weise ausgegeben werden kann.
	 * 
	 * @return das Spiel in Textformat
	 */
	public String toString();

}
