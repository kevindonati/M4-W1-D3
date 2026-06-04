package es3;

public class Main {
    static void main(String[] args) {
        Cliente cliente = new Cliente("Kevin Donati", "Kevindonati5@gmail.com", "13 febbraio 2026");
        Carrello carrello = new Carrello(cliente);
        carrello.setArticoli(new Articolo[]{
                new Articolo("Lampada led comodino", 19.99, 5),
                new Articolo("Videocamera", 519.99, 2),
                new Articolo("Tastiera pc meccanica", 199.99, 18),
                new Articolo("Iphone 17", 999.99, 1),
        });
        carrello.stampaCarrello();
    }
}
