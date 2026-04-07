package it.uniroma3.diadia;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

public class Partita {

    private Labirinto labirinto;
    private Giocatore giocatore;
    private boolean finita;
    private Stanza stanzaCorrente;

    public Partita() {
        this.labirinto = new Labirinto();
        this.giocatore = new Giocatore();
        this.stanzaCorrente = labirinto.getStanzaIniziale();
        this.finita = false;
    }

    public Stanza getStanzaCorrente() {
        return stanzaCorrente;
    }

    public void setStanzaCorrente(Stanza stanza) {
        this.stanzaCorrente = stanza;
    }

    public Stanza getStanzaVincente() {
        return labirinto.getStanzaVincente();
    }

    public boolean vinta() {
        return this.stanzaCorrente == this.getStanzaVincente();
    }

    public boolean isFinita() {
        return finita || vinta() || giocatore.getCfu() == 0;
    }

    public void setFinita() {
        this.finita = true;
    }

    public int getCfu() {
        return giocatore.getCfu();
    }

    public void setCfu(int cfu) {
        giocatore.setCfu(cfu);
    }

    public Giocatore getGiocatore() {
        return giocatore;
    }
}