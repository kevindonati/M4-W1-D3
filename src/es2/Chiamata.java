package es2;

public class Chiamata {
    private String durata;
    private String numero;

    public Chiamata(String durata, String numero) {
        this.durata = durata;
        this.numero = numero;
    }

    public String getDurata() {
        return durata;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "{durata='" + durata + " minuti" + '\'' + ", numero='" + numero + '\'' + "}";
    }
}
