package io.github.samuelbrito2535.arquiteturaspring.montadora;

public class Chave {
    private Montadora montadora;
    private String tipp;

    public String getTipp() {
        return tipp;
    }

    public void setTipp(String tipp) {
        this.tipp = tipp;
    }

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }
}
