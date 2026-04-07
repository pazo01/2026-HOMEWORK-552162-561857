package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

public class DiaDia {

    private IOConsole io;

    static final private String MESSAGGIO_BENVENUTO = ""+
            "Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
            "Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
            "I locali sono popolati da strani personaggi, " +
            "alcuni amici, altri... chissa!\n"+
            "Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
            "puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
            "o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
            "Per conoscere le istruzioni usa il comando 'aiuto'.";

    static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};

    private Partita partita;

    public DiaDia() {
        this.partita = new Partita();
        this.io = new IOConsole();
    }

    public void gioca() {
        String istruzione;

        io.mostraMessaggio(MESSAGGIO_BENVENUTO);

        do {
            istruzione = io.leggiRiga();
        } while (!processaIstruzione(istruzione));
    }

    private boolean processaIstruzione(String istruzione) {
        Comando comandoDaEseguire = new Comando(istruzione);
        String nomeComando = comandoDaEseguire.getNome();
        String parametro = comandoDaEseguire.getParametro();

        if (nomeComando == null) {
            io.mostraMessaggio("Comando sconosciuto");
            return false;
        }

        if (nomeComando.equals("fine")) {
            this.fine();
            return true;
        } 
        else if (nomeComando.equals("vai")) {
            this.vai(parametro);
        } 
        else if (nomeComando.equals("aiuto")) {
            this.aiuto();
        } 
        else if (nomeComando.equals("prendi")) {
            this.prendi(parametro);
        } 
        else if (nomeComando.equals("posa")) {
            this.posa(parametro);
        } 
        else {
            io.mostraMessaggio("Comando sconosciuto");
        }

        if (this.partita.vinta()) {
            io.mostraMessaggio("Hai vinto!");
            return true;
        }

        return false;
    }

    private void aiuto() {
        String messaggio = "";
        for (int i = 0; i < elencoComandi.length; i++) {
            messaggio += elencoComandi[i] + " ";
        }
        io.mostraMessaggio(messaggio);
    }

    private void vai(String direzione) {
        if (direzione == null) {
            io.mostraMessaggio("Dove vuoi andare ?");
            return;
        }

        Stanza prossimaStanza = this.partita.getStanzaCorrente().getStanzaAdiacente(direzione);

        if (prossimaStanza == null) {
            io.mostraMessaggio("Direzione inesistente");
        } else {
            this.partita.setStanzaCorrente(prossimaStanza);
            int cfu = this.partita.getCfu();
            this.partita.setCfu(cfu - 1);
        }

        io.mostraMessaggio(this.partita.getStanzaCorrente().getDescrizione());
    }

    private void prendi(String nomeAttrezzo) {
        if (nomeAttrezzo == null) {
            io.mostraMessaggio("Quale attrezzo vuoi prendere?");
            return;
        }

        Stanza stanzaCorrente = this.partita.getStanzaCorrente();
        Attrezzo attrezzo = stanzaCorrente.getAttrezzo(nomeAttrezzo);

        if (attrezzo == null) {
            io.mostraMessaggio("Attrezzo non presente nella stanza");
            return;
        }

        boolean aggiunto = this.partita.getGiocatore().getBorsa().addAttrezzo(attrezzo);

        if (!aggiunto) {
            io.mostraMessaggio("Non riesco a mettere l'attrezzo nella borsa");
            return;
        }

        stanzaCorrente.removeAttrezzo(attrezzo);
        io.mostraMessaggio("Hai preso: " + nomeAttrezzo);
        io.mostraMessaggio(this.partita.getGiocatore().getBorsa().toString());
    }

    private void posa(String nomeAttrezzo) {
        if (nomeAttrezzo == null) {
            io.mostraMessaggio("Quale attrezzo vuoi posare?");
            return;
        }

        Borsa borsa = this.partita.getGiocatore().getBorsa();
        Attrezzo attrezzo = borsa.removeAttrezzo(nomeAttrezzo);

        if (attrezzo == null) {
            io.mostraMessaggio("Attrezzo non presente nella borsa");
            return;
        }

        boolean aggiunto = this.partita.getStanzaCorrente().addAttrezzo(attrezzo);

        if (!aggiunto) {
            borsa.addAttrezzo(attrezzo);
            io.mostraMessaggio("Non c'e' spazio nella stanza per posare l'attrezzo");
            return;
        }

        io.mostraMessaggio("Hai posato: " + nomeAttrezzo);
    }

    private void fine() {
        io.mostraMessaggio("Grazie di aver giocato!");
    }

    public static void main(String[] argc) {
        DiaDia gioco = new DiaDia();
        gioco.gioca();
    }
}