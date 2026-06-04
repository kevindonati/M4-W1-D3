package es1;

public class Rectangle {
    private double altezza;
    private double larghezza;

    public Rectangle(double altezza, double larghezza) {
        this.altezza = altezza;
        this.larghezza = larghezza;
    }

    public double getAltezza() {
        return altezza;
    }

    public double getLarghezza() {
        return larghezza;
    }

    public double getPerimetro() {
        return 2 * (this.larghezza + this.altezza);
    }

    public double getArea() {
        return this.larghezza * this.altezza;
    }

    public static void stampaRettangolo(Rectangle rect) {
        System.out.println("Perimetro: " + rect.getPerimetro() + ". Area: " + rect.getArea());
    }

    public static void stampaDueRettangoli(Rectangle rect, Rectangle rect2) {
        System.out.println("Primo rettangolo");
        System.out.println("Perimetro: " + rect.getPerimetro() + ". Area: " + rect.getArea());
        System.out.println("Secondo rettangolo");
        System.out.println("Perimetro: " + rect2.getPerimetro() + ". Area: " + rect2.getArea());
        double sommaP = rect2.getPerimetro() + rect.getPerimetro();
        double sommaA = rect2.getArea() + rect.getArea();

        System.out.println("Somma perimetri: " + sommaP + ". Somma aree: " + sommaA);
    }
}
