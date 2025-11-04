# 🐍 Paradiesspiel  
**Labor Programmieren – Wintersemester 2025/2026**  
Ostfalia Hochschule für angewandte Wissenschaften  
Prof. Dr. Carsten Meyer • Matthias Gründel • Martin Krone • Marcel Kruse  

---

## 🎯 Ziel
Das Ziel des Labors ist die sukzessive Programmierung einer einfachen Simulation eines Brettspiels,  
in dem Figuren verschiedene Hindernisse überwinden müssen, um ans Ziel zu kommen  
(Idee und Realisierung: **Denise Dick**, der hier herzlich gedankt wird).

---

## 🕰️ Vorgeschichte
Als Vorlage diente das Spiel **„Das Gänsespiel“**, eines der ältesten Brettspiele Europas,  
dessen Ursprung womöglich im alten Ägypten liegt.  
Das seit 3000 v. Chr. überlieferte Spiel **Mehen** („eingerollt“), dessen kreisrundes Spielbrett die Form einer eingerollten Schlange hat,  
gilt als Vorläufer des Gänsespiels.  
Das Gänsespiel in seiner heutigen Form ist in Europa seit dem 15. Jahrhundert bekannt.

Das ursprüngliche Spiel handelt von Lebewesen, die ins Paradies gelangen wollen.  
Die Abfolge der Felder kann als Abbild des menschlichen Lebensweges interpretiert werden –  
ein Wechselspiel zwischen Glück und Pech, Fortschritt und Rückschritt, Gewinn und Verlust –  
mit dem **Ziel, das Paradies zu erreichen.**

Die hier zu implementierende Simulation ist eine angepasste Version mit eigenen Spielregeln  
und trägt den Namen **„Paradiesspiel“**.

---

## 🎲 Das Paradiesspiel

### 🧑‍🤝‍🧑 Spieler
Paradiesspiel wird von **2 bis 6 Spielern** gespielt.  
Jeder Spieler erhält eine **Farbe** und in der Regel **zwei Figuren**.  
Gewonnen hat der Spieler, der **alle seine Figuren ins Paradies** gebracht hat.

---

### 🎲 Würfel
Es gibt **zwei verschiedene Würfel**:

- **Würfel 1 (Farbenwürfel):**  
  Entscheidet, welcher Spieler an der Reihe ist.  
  Die Anzahl der Würfelseiten entspricht der Anzahl der Spieler.

- **Würfel 2 (Zahlenwürfel):**  
  Besteht aus den Zahlen 1–6 und gibt an, wie viele Felder sich die Figur bewegt.  
  Bei jedem Zug wird **zweimal** mit diesem Würfel geworfen.

---

### 🧍 Figuren
Die Figuren bewegen sich auf dem Spielbrett von Feld zu Feld.  
Die Bewegung wird durch die gewürfelten Augenzahlen und das Zielfeld-Ereignis bestimmt.  

Zur automatischen Testbarkeit müssen Figuren **standardisierte Namen** tragen:

| Farbe | Figuren |
|--------|----------|
| BLAU | BLAU-A, BLAU-B |
| ROT | ROT-A, ROT-B |
| ... | Weitere Farben analog |

---

### 🪶 Spielbrett
Das Spielbrett besteht aus **64 Feldern**:

- Startfeld (Nr. 0)  
- Paradies (Nr. 63)  
- Ereignisfelder  
- Standardfelder  

---

### 🌈 Ereignisfelder

| Feldtyp | Position(en) | Aktion |
|----------|---------------|--------|
| **Pech** | 5, 9 | Figur muss um die gewürfelten Augen zurück. |
| **Brücke** | 6 | Figur überspringt 6 Felder vorwärts (Sonderregeln siehe unten). |
| **Glück** | 14, 18, 27, 32, 36, 50 | Figur darf um die gewürfelten Augen vorwärts gehen. |
| **Labyrinth** | 19 | Spieler muss eine Runde aussetzen. |
| **Desaster** | 24, 41, 54 | Figur muss um den doppelten Wert zurück. |
| **Aufschwung** | 52 | Bei zwei Sechsern: direkter Einzug ins Paradies. |
| **Neuanfang** | 58 | Figur muss zurück zum Startfeld. |

#### Beispiel Brücke-Feld
- (a) Figur von Feld 4 mit Wurf 2 → landet auf Feld 12  
- (b) Figur von Feld 4 mit Wurf 5 → landet auf Feld 15  
- (c) Figur rückwärts mit Ziel Brücke → landet auf Feld 12  
- (d) Figur rückwärts ohne Ziel Brücke → keine Wirkung

---

### 🏁 Spielstart
Nach Wahl der Spielerzahl erhält jeder eine Farbe gemäß der Reihenfolge der Enum-Klasse `Farbe`.  
Alle Figuren starten auf Feld Nr. **0 (Startfeld)**.

---

### 🕹️ Spielverlauf
1. Es wird mit dem **Farbenwürfel** geworfen, um den Spieler am Zug zu bestimmen.  
2. Der Spieler würfelt **zweimal mit dem Zahlenwürfel**; die Summe ergibt die Bewegung.  
3. Der Spieler wählt eine seiner Figuren und bewegt sie entsprechend.  
4. Trifft die Figur ein **Ereignisfeld**, wird dessen Aktion ausgeführt.  
   (Einzige Ausnahme: „Brücke“ wirkt sofort, auch wenn das Ziel noch nicht erreicht ist.)
5. Danach wird der nächste Spieler bestimmt und der Ablauf wiederholt sich.

---

### 🏆 Spielende
Gewonnen hat der Spieler, der **als erster alle seine Figuren ins Paradies** gebracht hat.  
Nach Erreichen des Paradieses ist das Spiel beendet; weitere Züge haben keinen Einfluss.

---
