package es3;

import java.util.Random;

public class Articolo {
    private int codiceArticolo;
    private String descrizione;
    private double prezzo;
    private int numeroPezziMagazzino;

    public Articolo(String descrizione, double prezzo, int numeroPezziMagazzino) {
        Random random = new Random();
        this.codiceArticolo = random.nextInt(1, 99999999);
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.numeroPezziMagazzino = numeroPezziMagazzino;
    }

    public double getPrezzo() {
        return prezzo;
    }

    @Override
    public String toString() {
        return "\nArticolo{\n" +
                "codiceArticolo=" + codiceArticolo +
                ", \ndescrizione='" + descrizione + '\'' +
                ", \nprezzo=" + prezzo +
                ", \nnumeroPezziMagazzino=" + numeroPezziMagazzino +
                '}';
    }
}
