package de.ostfalia.prog.ws25;

import java.util.Random;
import de.ostfalia.prog.ws25.enums.Farbe;

public class FarbWuerfel {

    private Random random;
    private Farbe[] farben;

    public FarbWuerfel(Farbe[] farben) {
        this.random = new Random();
        this.farben = farben;
    }

    public Farbe wuerfeln() {
        int index = random.nextInt(farben.length);
        return farben[index];
    }
}
