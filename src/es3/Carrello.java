package es3;

import java.util.Arrays;

public class Carrello {
    private Cliente clienteAssociato;
    private Articolo[] articoli;
    private double costoTotale;

    public Carrello(Cliente clienteAssociato) {
        this.clienteAssociato = clienteAssociato;
        this.articoli = new Articolo[0];
        this.costoTotale = 0;
    }

    public void setArticoli(Articolo[] articoli) {
        this.articoli = articoli;
        costoTotale = 0;

        for (int i = 0; i < articoli.length; i++) {
            costoTotale += articoli[i].getPrezzo();
        }
    }

    public void stampaCarrello() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Carrello{" +
                clienteAssociato +
                Arrays.toString(articoli) + "\nCosto totale carrello: " +
                costoTotale +
                '}';
    }
}
