package es2;

public class Main {
    static void main(String[] args) {

        SIM Sim1 = new SIM("3286418964");
        Sim1.setListaChiamate(new Chiamata[]{
                new Chiamata("5", "251565896"),
                new Chiamata("2", "275242252"),
                new Chiamata("9", "278242783"),
                new Chiamata("13", "878352793275"),
                new Chiamata("4", "7279325373")

        });
        SIM.stampaDatiSim(Sim1);
    }
}

