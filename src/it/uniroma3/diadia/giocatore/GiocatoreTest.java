package it.uniroma3.diadia.giocatore;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GiocatoreTest {

    @Test
    public void testCfuIniziali() {
        Giocatore giocatore = new Giocatore();
        assertEquals(20, giocatore.getCfu());
    }

    @Test
    public void testSetCfu() {
        Giocatore giocatore = new Giocatore();
        giocatore.setCfu(10);

        assertEquals(10, giocatore.getCfu());
    }

    @Test
    public void testGiocatoreHaBorsa() {
        Giocatore giocatore = new Giocatore();
        assertNotNull(giocatore.getBorsa());
    }
}