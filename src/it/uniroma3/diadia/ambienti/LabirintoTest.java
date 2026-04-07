package it.uniroma3.diadia.ambienti;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LabirintoTest {

    @Test
    public void testStanzaIniziale() {
        Labirinto labirinto = new Labirinto();
        assertEquals("Atrio", labirinto.getStanzaIniziale().getNome());
    }

    @Test
    public void testStanzaVincente() {
        Labirinto labirinto = new Labirinto();
        assertEquals("Biblioteca", labirinto.getStanzaVincente().getNome());
    }

    @Test
    public void testLabirintoCollegaAtrioABibliotecaANord() {
        Labirinto labirinto = new Labirinto();
        Stanza atrio = labirinto.getStanzaIniziale();

        assertEquals("Biblioteca", atrio.getStanzaAdiacente("nord").getNome());
    }
}