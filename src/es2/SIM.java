package es2;

import java.util.Arrays;

public class SIM {
    private String numero;
    private double credito;
    private Chiamata[] listaChiamate;

    public SIM(String numero) {
        this.numero = numero;
        this.credito = 0;
        this.listaChiamate = new Chiamata[0];
    }

    public static void stampaDatiSim(SIM sim) {
        System.out.println("Numero di telefono: " + sim.numero + "\nSaldo disponibile: " + sim.credito + "\nUltime chiamate: " + Arrays.toString(sim.listaChiamate));
    }

    public void setListaChiamate(Chiamata[] listaChiamate) {
        this.listaChiamate = listaChiamate;
    }
}
