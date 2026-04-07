package it.uniroma3.diadia.giocatore;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class BorsaTest {

    @Test
    public void testBorsaVuotaAllInizio() {
        Borsa borsa = new Borsa();
        assertTrue(borsa.isEmpty());
    }

    @Test
    public void testAddAttrezzo() {
        Borsa borsa = new Borsa();
        Attrezzo osso = new Attrezzo("osso", 1);

        assertTrue(borsa.addAttrezzo(osso));
        assertTrue(borsa.hasAttrezzo("osso"));
    }

    @Test
    public void testRemoveAttrezzoPresente() {
        Borsa borsa = new Borsa();
        Attrezzo osso = new Attrezzo("osso", 1);
        borsa.addAttrezzo(osso);

        Attrezzo rimosso = borsa.removeAttrezzo("osso");

        assertEquals(osso, rimosso);
        assertFalse(borsa.hasAttrezzo("osso"));
    }

    @Test
    public void testRemoveAttrezzoAssente() {
        Borsa borsa = new Borsa();

        assertNull(borsa.removeAttrezzo("osso"));
    }

    @Test
    public void testNonAggiungeAttrezzoSeSuperaPesoMax() {
        Borsa borsa = new Borsa(2);
        Attrezzo martello = new Attrezzo("martello", 3);

        assertFalse(borsa.addAttrezzo(martello));
    }
}