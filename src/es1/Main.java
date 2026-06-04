package es1;

public class Main {
    static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle(12, 7);
        Rectangle rectangle2 = new Rectangle(9, 8);
        Rectangle.stampaRettangolo(rectangle1);
        Rectangle.stampaDueRettangoli(rectangle1, rectangle2);
    }
}
