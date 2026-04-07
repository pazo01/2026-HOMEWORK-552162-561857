package it.uniroma3.diadia.ambienti;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaTest {

    @Test
    public void testNomeStanza() {
        Stanza stanza = new Stanza("Aula");
        assertEquals("Aula", stanza.getNome());
    }

    @Test
    public void testStanzaAdiacente() {
        Stanza s1 = new Stanza("Aula");
        Stanza s2 = new Stanza("Corridoio");
        s1.impostaStanzaAdiacente("nord", s2);

        assertEquals(s2, s1.getStanzaAdiacente("nord"));
    }

    @Test
    public void testAddAttrezzo() {
        Stanza stanza = new Stanza("Aula");
        Attrezzo attrezzo = new Attrezzo("martello", 2);

        assertTrue(stanza.addAttrezzo(attrezzo));
        assertTrue(stanza.hasAttrezzo("martello"));
    }

    @Test
    public void testGetAttrezzoPresente() {
        Stanza stanza = new Stanza("Aula");
        Attrezzo osso = new Attrezzo("osso", 1);
        stanza.addAttrezzo(osso);

        assertEquals(osso, stanza.getAttrezzo("osso"));
    }

    @Test
    public void testGetAttrezzoAssente() {
        Stanza stanza = new Stanza("Aula");

        assertNull(stanza.getAttrezzo("osso"));
    }

    @Test
    public void testRemoveAttrezzoPresente() {
        Stanza stanza = new Stanza("Aula");
        Attrezzo osso = new Attrezzo("osso", 1);
        stanza.addAttrezzo(osso);

        assertTrue(stanza.removeAttrezzo(osso));
        assertFalse(stanza.hasAttrezzo("osso"));
    }

    @Test
    public void testRemoveAttrezzoAssente() {
        Stanza stanza = new Stanza("Aula");
        Attrezzo osso = new Attrezzo("osso", 1);

        assertFalse(stanza.removeAttrezzo(osso));
    }

    @Test
    public void testRemoveAttrezzoTraDueAttrezzi() {
        Stanza stanza = new Stanza("Aula");
        Attrezzo osso = new Attrezzo("osso", 1);
        Attrezzo lanterna = new Attrezzo("lanterna", 3);

        stanza.addAttrezzo(osso);
        stanza.addAttrezzo(lanterna);

        assertTrue(stanza.removeAttrezzo(osso));
        assertFalse(stanza.hasAttrezzo("osso"));
        assertTrue(stanza.hasAttrezzo("lanterna"));
    }
}