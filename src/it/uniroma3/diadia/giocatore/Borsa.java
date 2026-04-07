package it.uniroma3.diadia.giocatore;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Borsa {

    public final static int DEFAULT_PESO_MAX_BORSA = 10;

    private Attrezzo[] attrezzi;
    private int numeroAttrezzi;
    private int pesoMax;

    public Borsa() {
        this(DEFAULT_PESO_MAX_BORSA);
    }

    public Borsa(int pesoMax) {
        this.pesoMax = pesoMax;
        this.attrezzi = new Attrezzo[10];
        this.numeroAttrezzi = 0;
    }

    public boolean addAttrezzo(Attrezzo attrezzo) {
        if (this.getPeso() + attrezzo.getPeso() > this.getPesoMax())
            return false;

        if (this.numeroAttrezzi == 10)
            return false;

        this.attrezzi[this.numeroAttrezzi] = attrezzo;
        this.numeroAttrezzi++;
        return true;
    }

    public int getPesoMax() {
        return pesoMax;
    }

    public int getPeso() {
        int peso = 0;
        for (int i = 0; i < this.numeroAttrezzi; i++)
            peso += this.attrezzi[i].getPeso();
        return peso;
    }

    public boolean isEmpty() {
        return this.numeroAttrezzi == 0;
    }

    public Attrezzo getAttrezzo(String nome) {
        for (int i = 0; i < this.numeroAttrezzi; i++) {
            if (this.attrezzi[i].getNome().equals(nome))
                return this.attrezzi[i];
        }
        return null;
    }

    public boolean hasAttrezzo(String nome) {
        return this.getAttrezzo(nome) != null;
    }

    public Attrezzo removeAttrezzo(String nome) {
        for (int i = 0; i < this.numeroAttrezzi; i++) {
            if (this.attrezzi[i].getNome().equals(nome)) {
                Attrezzo a = this.attrezzi[i];

                for (int j = i; j < this.numeroAttrezzi - 1; j++) {
                    this.attrezzi[j] = this.attrezzi[j + 1];
                }

                this.attrezzi[this.numeroAttrezzi - 1] = null;
                this.numeroAttrezzi--;

                return a;
            }
        }
        return null;
    }

    public String toString() {
        if (this.isEmpty())
            return "Borsa vuota";

        String s = "Contenuto borsa (" + getPeso() + "/" + getPesoMax() + "): ";
        for (int i = 0; i < this.numeroAttrezzi; i++)
            s += this.attrezzi[i] + " ";

        return s;
    }
}