package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

    rectangulo prueba = new rectangulo(4,5,"Verde");

    System.out.println(prueba.toString());
    prueba.setColor("Azul");
    System.out.println(prueba.toString());

    }
}
