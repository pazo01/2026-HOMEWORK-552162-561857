package it.uniroma3.diadia;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PartitaTest {

    @Test
    public void testPartitaNonFinitaAllInizio() {
        Partita partita = new Partita();
        assertFalse(partita.isFinita());
    }

    @Test
    public void testPartitaVinta() {
        Partita partita = new Partita();
        partita.setStanzaCorrente(partita.getStanzaVincente());

        assertTrue(partita.vinta());
    }

    @Test
    public void testCfuIniziali() {
        Partita partita = new Partita();
        assertEquals(20, partita.getCfu());
    }

    @Test
    public void testStanzaInizialeAtrio() {
        Partita partita = new Partita();
        assertEquals("Atrio", partita.getStanzaCorrente().getNome());
    }

    @Test
    public void testSetFinita() {
        Partita partita = new Partita();
        partita.setFinita();

        assertTrue(partita.isFinita());
    }

    @Test
    public void testPartitaFinitaConCfuZero() {
        Partita partita = new Partita();
        partita.setCfu(0);

        assertTrue(partita.isFinita());
    }
}