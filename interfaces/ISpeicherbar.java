package de.ostfalia.prog.ws25.interfaces;

import java.io.IOException;

/**
 * Erweitert das Spiel Paradiesspiel, so dass eine Spielstellung gespeichert und
 * geladen werden kann.
 * 
 * @author M. Gruendel, D. Dick
 * @since WS 2020/2021
 */
public interface ISpeicherbar {

	/**
	 * Die Methode speichert in eine Datei den momentanen Spielzustand, so dass nach
	 * dem Laden das Weiterspielen möglich ist.
	 * 
	 * Methode wird erst ab der 4. Aufgabe implementiert.
	 * 
	 * @param dateiName Name der Datei bzw. den kompletten Pfad, wo die Datei
	 *                  gespeichert wird
	 */
	public void speichern(String dateiName) throws IOException;

	/**
	 * Die Methode liest eine Datei und konfiguriert das Spiel, wie es dort
	 * gespeichert ist, so dass nach dem Laden das Weiterspielen möglich ist.
	 * 
	 * Das heißt, die Figuren werden auf die Position gebracht wie sie gespeichert
	 * wurden und, falls ein oder mehrere Spieler aussetzen müssen, ist auch
	 * bekannt.
	 * 
	 * Methode wird erst ab der 4. Aufgabe implementiert.
	 * 
	 * @param dateiName Der Name der Datei, wo die gewünschte Spielkonfiguration
	 *                  gespeichert ist.
	 * @return eine Instanz der Klasse, die IParadiesspiel implementiert
	 */

	public static IParadiesspiel laden(String dateiName) throws Exception {
		throw new NoSuchMethodException("Methode laden(String) muss überschrieben werden.");
	}
}