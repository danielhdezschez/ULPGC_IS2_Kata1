package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

    Rectangulo prueba = new Rectangulo(4,5,"Verde");

    System.out.println("Nuestro rectangulo tiene de largo " + prueba.getlargo() + " de alto " + prueba.getAltura() + "y de color" + prueba.getColor());
    prueba.setColor("Azul");
    System.out.println("Nuestro rectangulo tiene de largo " + prueba.getlargo() + " de alto " + prueba.getAltura() + "y de color" + prueba.getColor());

    }
}
